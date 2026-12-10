package com.aditya.pulseforge.event;

import com.aditya.pulseforge.config.KafkaConfig;
import com.aditya.pulseforge.service.IncidentAnalysisService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
import tools.jackson.databind.json.JsonMapper;

/**
 * Second consumer group on the same topic.
 * notification-service and ai-analysis-service each get EVERY event, independently.
 */
@Component
public class AiAnalysisConsumer {

    private static final Logger log = LoggerFactory.getLogger(AiAnalysisConsumer.class);

    private final JsonMapper jsonMapper;
    private final IncidentAnalysisService analysisService;

    public AiAnalysisConsumer(JsonMapper jsonMapper, IncidentAnalysisService analysisService) {
        this.jsonMapper = jsonMapper;
        this.analysisService = analysisService;
    }

    @KafkaListener(topics = KafkaConfig.INCIDENT_EVENTS_TOPIC, groupId = "ai-analysis-service")
    public void handle(String message) {
        IncidentCreatedEvent event = jsonMapper.readValue(message, IncidentCreatedEvent.class);
        log.info("AI analysis requested for incident {} on thread {}",
                event.incidentId(), Thread.currentThread().getName());
        analysisService.analyzeIncident(event.incidentId());
    }
}
