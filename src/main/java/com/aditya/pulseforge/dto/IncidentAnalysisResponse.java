package com.aditya.pulseforge.dto;

import com.aditya.pulseforge.entity.IncidentAnalysis;
import com.aditya.pulseforge.enums.AnalysisStatus;
import com.aditya.pulseforge.enums.IncidentSeverity;

import java.time.LocalDateTime;
import java.util.List;

public record IncidentAnalysisResponse(
        Integer incidentId,
        AnalysisStatus status,
        String summary,
        String probableRootCause,
        List<String> suggestedSteps,
        IncidentSeverity suggestedSeverity,
        boolean severityMismatch,
        String provider,
        String model,
        Long inputTokens,
        Long outputTokens,
        String errorMessage,
        LocalDateTime createdAt
) {
    public static IncidentAnalysisResponse from(IncidentAnalysis a, Integer incidentId) {
        List<String> steps = a.getSuggestedSteps() == null || a.getSuggestedSteps().isBlank()
                ? List.of()
                : List.of(a.getSuggestedSteps().split("\n"));

        return new IncidentAnalysisResponse(
                incidentId,
                a.getStatus(),
                a.getSummary(),
                a.getProbableRootCause(),
                steps,
                a.getSuggestedSeverity(),
                a.isSeverityMismatch(),
                a.getProvider(),
                a.getModel(),
                a.getInputTokens(),
                a.getOutputTokens(),
                a.getErrorMessage(),
                a.getCreatedAt());
    }
}
