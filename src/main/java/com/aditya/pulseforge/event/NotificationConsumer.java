package com.aditya.pulseforge.event;

import com.aditya.pulseforge.config.KafkaConfig;
import com.aditya.pulseforge.enums.IncidentSeverity;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
import tools.jackson.databind.json.JsonMapper;

@Component
public class NotificationConsumer {

    private static final Logger log = LoggerFactory.getLogger(NotificationConsumer.class);

    private final JsonMapper jsonMapper;

    public NotificationConsumer(JsonMapper jsonMapper) {
        this.jsonMapper = jsonMapper;
    }

    @KafkaListener(topics = KafkaConfig.INCIDENT_EVENTS_TOPIC, groupId = "notification-service")
    public void handle(String message) {

        IncidentCreatedEvent event = jsonMapper.readValue(message, IncidentCreatedEvent.class);

        log.info("Received event for incident {} on thread {}",
                event.incidentId(), Thread.currentThread().getName());

        if (event.severity() == IncidentSeverity.CRITICAL) {
            log.info("🚨 Notifying team about CRITICAL incident: {}", event.title());
        }
    }
}
