package com.aditya.pulseforge.event;

import com.aditya.pulseforge.config.KafkaConfig;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;
import tools.jackson.databind.json.JsonMapper;

@Component
public class IncidentEventPublisher {

    private static final Logger log = LoggerFactory.getLogger(IncidentEventPublisher.class);

    private final KafkaTemplate<String, String> kafkaTemplate;
    private final JsonMapper jsonMapper;

    public IncidentEventPublisher(KafkaTemplate<String, String> kafkaTemplate,
                                  JsonMapper jsonMapper) {
        this.kafkaTemplate = kafkaTemplate;
        this.jsonMapper = jsonMapper;
    }

    // Runs ONLY after the DB transaction commits successfully
    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
    public void onIncidentCreated(IncidentCreatedEvent event) {

        String key = event.incidentId().toString();          // same incident → same partition → ordered
        String json = jsonMapper.writeValueAsString(event);  // object → JSON text

        kafkaTemplate.send(KafkaConfig.INCIDENT_EVENTS_TOPIC, key, json)
                .whenComplete((result, ex) -> {               // CompletableFuture callback, non-blocking
                    if (ex != null) {
                        log.error("Failed to publish event for incident {}", key, ex);
                    } else {
                        log.info("Published incident {} → partition {}, offset {}",
                                key,
                                result.getRecordMetadata().partition(),
                                result.getRecordMetadata().offset());
                    }
                });
    }
}
