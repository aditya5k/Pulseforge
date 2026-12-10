package com.aditya.pulseforge.service;

import com.aditya.pulseforge.ai.AiAnalysisResult;
import com.aditya.pulseforge.ai.AnalysisInput;
import com.aditya.pulseforge.ai.AnalyzerResponse;
import com.aditya.pulseforge.ai.IncidentAnalyzer;
import com.aditya.pulseforge.dto.IncidentAnalysisResponse;
import com.aditya.pulseforge.entity.Incident;
import com.aditya.pulseforge.entity.IncidentAnalysis;
import com.aditya.pulseforge.enums.AnalysisStatus;
import com.aditya.pulseforge.exception.ResourceNotFoundException;
import com.aditya.pulseforge.repository.IncidentAnalysisRepository;
import com.aditya.pulseforge.repository.IncidentRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
public class IncidentAnalysisService {

    private static final Logger log = LoggerFactory.getLogger(IncidentAnalysisService.class);

    private final IncidentRepository incidentRepository;
    private final IncidentAnalysisRepository analysisRepository;
    private final IncidentAnalyzer analyzer;

    public IncidentAnalysisService(IncidentRepository incidentRepository,
                                   IncidentAnalysisRepository analysisRepository,
                                   IncidentAnalyzer analyzer) {
        this.incidentRepository = incidentRepository;
        this.analysisRepository = analysisRepository;
        this.analyzer = analyzer;
    }

    /**
     * Called by the Kafka consumer.
     * NOT @Transactional on purpose: the AI call can take seconds, and we must not hold
     * a DB connection/transaction open while waiting for it. Each repository call runs
     * in its own short transaction.
     */
    public void analyzeIncident(Integer incidentId) {

        // Idempotency: Kafka delivers "at least once", so the same event can arrive twice.
        if (analysisRepository.existsByIncident_Id(incidentId)) {
            log.info("Incident {} already analyzed, skipping duplicate event", incidentId);
            return;
        }

        Optional<Incident> found = incidentRepository.findWithServiceById(incidentId);
        if (found.isEmpty()) {
            log.warn("Incident {} not found (deleted before analysis?), skipping", incidentId);
            return;
        }
        Incident incident = found.get();

        IncidentAnalysis analysis = new IncidentAnalysis();
        analysis.setIncident(incident);

        try {
            AnalyzerResponse response = analyzer.analyze(toInput(incident));
            fillFromResult(analysis, response, incident);
            analysis.setStatus(AnalysisStatus.COMPLETED);
            log.info("Incident {} analyzed by {} ({} in / {} out tokens)", incidentId,
                    response.provider(), response.inputTokens(), response.outputTokens());
        } catch (RuntimeException e) {
            // AI failure must never break anything else: record it and move on.
            log.error("AI analysis failed for incident {}: {}", incidentId, e.getMessage());
            analysis.setStatus(AnalysisStatus.FAILED);
            analysis.setProvider("unknown");
            analysis.setErrorMessage(truncate(e.getMessage(), 1000));
        }

        analysisRepository.save(analysis);
    }

    @Transactional(readOnly = true)
    public IncidentAnalysisResponse getAnalysis(Integer incidentId) {
        IncidentAnalysis analysis = analysisRepository.findByIncident_Id(incidentId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "No analysis yet for incident " + incidentId));
        return IncidentAnalysisResponse.from(analysis, incidentId);
    }

    private AnalysisInput toInput(Incident incident) {
        String serviceName = incident.getService() != null ? incident.getService().getName() : "unknown";
        return new AnalysisInput(
                incident.getId(),
                incident.getTitle(),
                incident.getDescription(),
                incident.getSeverity(),
                incident.getEnvironment(),
                serviceName);
    }

    private void fillFromResult(IncidentAnalysis analysis, AnalyzerResponse response, Incident incident) {
        AiAnalysisResult result = response.result();
        analysis.setSummary(truncate(result.summary(), 500));
        analysis.setProbableRootCause(truncate(result.probableRootCause(), 2000));
        analysis.setSuggestedSteps(result.suggestedSteps() == null
                ? null
                : String.join("\n", result.suggestedSteps()));
        analysis.setSuggestedSeverity(result.suggestedSeverity());
        // AI only SUGGESTS. We flag a disagreement; we never change the real severity.
        analysis.setSeverityMismatch(result.suggestedSeverity() != null
                && result.suggestedSeverity() != incident.getSeverity());
        analysis.setProvider(response.provider());
        analysis.setModel(response.model());
        analysis.setInputTokens(response.inputTokens());
        analysis.setOutputTokens(response.outputTokens());
    }

    private static String truncate(String s, int max) {
        if (s == null) {
            return null;
        }
        return s.length() <= max ? s : s.substring(0, max);
    }
}
