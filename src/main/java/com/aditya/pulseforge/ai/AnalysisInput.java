package com.aditya.pulseforge.ai;

import com.aditya.pulseforge.enums.IncidentSeverity;

/**
 * The incident data an analyzer is allowed to see.
 * A plain record (not the JPA entity), so analyzers never touch the database
 * and never trigger lazy loading.
 */
public record AnalysisInput(
        Integer incidentId,
        String title,
        String description,
        IncidentSeverity reportedSeverity,
        String environment,
        String serviceName
) {}
