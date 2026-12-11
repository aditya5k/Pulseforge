package com.aditya.pulseforge.event;

import com.aditya.pulseforge.config.KafkaConfig;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.support.KafkaHeaders;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.stereotype.Component;

/**
 * Watches the dead-letter topic and logs what landed there and why.
 * In a real company this would raise an alert (Slack, PagerDuty) for an engineer to check.
 * It only logs, so it can never fail itself (no loop of DLT → DLT).
 */
@Component
public class DeadLetterConsumer {

    private static final Logger log = LoggerFactory.getLogger(DeadLetterConsumer.class);

    @KafkaListener(topics = KafkaConfig.INCIDENT_EVENTS_DLT, groupId = "dlt-monitor")
    public void handle(String message,
                       @Header(name = KafkaHeaders.DLT_EXCEPTION_MESSAGE, required = false) String error,
                       @Header(name = KafkaHeaders.DLT_ORIGINAL_TOPIC, required = false) String originalTopic) {
        log.error("☠️ Dead letter from {}: error=[{}] message=[{}]", originalTopic, error, message);
    }
}
