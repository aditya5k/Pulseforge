package com.aditya.pulseforge.event;

import com.aditya.pulseforge.enums.IncidentSeverity;

import java.time.LocalDateTime;

public record IncidentCreatedEvent(
        Integer incidentId,
        String title,
        IncidentSeverity severity,
        Integer serviceId,
        LocalDateTime occurredAt
) {}