package com.aditya.pulseforge.service;

import com.aditya.pulseforge.ai.AiAnalysisException;
import com.aditya.pulseforge.ai.AiAnalysisResult;
import com.aditya.pulseforge.ai.AnalyzerResponse;
import com.aditya.pulseforge.ai.IncidentAnalyzer;
import com.aditya.pulseforge.entity.Incident;
import com.aditya.pulseforge.entity.IncidentAnalysis;
import com.aditya.pulseforge.entity.MonitoredService;
import com.aditya.pulseforge.enums.AnalysisStatus;
import com.aditya.pulseforge.enums.IncidentSeverity;
import com.aditya.pulseforge.repository.IncidentAnalysisRepository;
import com.aditya.pulseforge.repository.IncidentRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class IncidentAnalysisServiceTest {

    @Mock private IncidentRepository incidentRepository;
    @Mock private IncidentAnalysisRepository analysisRepository;
    @Mock private IncidentAnalyzer analyzer;

    @InjectMocks private IncidentAnalysisService service;

    private Incident incident(IncidentSeverity severity) {
        MonitoredService ms = new MonitoredService();
        ms.setName("payment-service");
        Incident incident = new Incident();
        incident.setId(5);
        incident.setTitle("Payment gateway down");
        incident.setSeverity(severity);
        incident.setEnvironment("PRODUCTION");
        incident.setService(ms);
        return incident;
    }

    @Test
    void analyzeIncident_savesCompletedAnalysisAndFlagsSeverityMismatch() {
        when(analysisRepository.existsByIncident_Id(5)).thenReturn(false);
        when(incidentRepository.findWithServiceById(5)).thenReturn(Optional.of(incident(IncidentSeverity.LOW)));
        when(analyzer.analyze(any())).thenReturn(new AnalyzerResponse(
                new AiAnalysisResult("Payments down", "Gateway outage",
                        List.of("Check gateway status", "Check recent deploys"), IncidentSeverity.CRITICAL),
                "claude", "claude-opus-5-5", 900L, 300L));

        service.analyzeIncident(5);

        ArgumentCaptor<IncidentAnalysis> saved = ArgumentCaptor.forClass(IncidentAnalysis.class);
        verify(analysisRepository).save(saved.capture());
        IncidentAnalysis a = saved.getValue();
        assertThat(a.getStatus()).isEqualTo(AnalysisStatus.COMPLETED);
        assertThat(a.isSeverityMismatch()).isTrue();          // reported LOW, suggested CRITICAL
        assertThat(a.getSuggestedSteps()).isEqualTo("Check gateway status\nCheck recent deploys");
        assertThat(a.getInputTokens()).isEqualTo(900L);
    }

    @Test
    void analyzeIncident_skipsDuplicateEvent() {
        when(analysisRepository.existsByIncident_Id(5)).thenReturn(true);

        service.analyzeIncident(5);

        verifyNoInteractions(analyzer);                        // no second (paid) AI call
        verify(analysisRepository, never()).save(any());
    }

    @Test
    void analyzeIncident_whenAiFails_savesFailedAnalysis() {
        when(analysisRepository.existsByIncident_Id(5)).thenReturn(false);
        when(incidentRepository.findWithServiceById(5)).thenReturn(Optional.of(incident(IncidentSeverity.HIGH)));
        when(analyzer.analyze(any())).thenThrow(new AiAnalysisException("Spring AI call failed: connection refused"));

        service.analyzeIncident(5);

        ArgumentCaptor<IncidentAnalysis> saved = ArgumentCaptor.forClass(IncidentAnalysis.class);
        verify(analysisRepository).save(saved.capture());
        assertThat(saved.getValue().getStatus()).isEqualTo(AnalysisStatus.FAILED);
        assertThat(saved.getValue().getErrorMessage()).contains("connection refused");
    }

    @Test
    void analyzeIncident_whenIncidentDeleted_doesNothing() {
        when(analysisRepository.existsByIncident_Id(5)).thenReturn(false);
        when(incidentRepository.findWithServiceById(5)).thenReturn(Optional.empty());

        service.analyzeIncident(5);

        verifyNoInteractions(analyzer);
        verify(analysisRepository, never()).save(any());
    }
}
