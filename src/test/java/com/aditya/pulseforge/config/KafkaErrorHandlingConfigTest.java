package com.aditya.pulseforge.config;

import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.apache.kafka.common.TopicPartition;
import org.junit.jupiter.api.Test;
import org.springframework.kafka.core.KafkaOperations;
import org.springframework.kafka.listener.DefaultErrorHandler;
import tools.jackson.core.JacksonException;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.mock;

class KafkaErrorHandlingConfigTest {

    @SuppressWarnings("unchecked")
    private final DefaultErrorHandler handler = new KafkaErrorHandlingConfig()
            .kafkaErrorHandler(mock(KafkaOperations.class));

    @Test
    void badJson_isNotRetried() {
        // removeClassification returns the stored rule: false = "not retryable"
        assertThat(handler.removeClassification(JacksonException.class)).isFalse();
    }

    @Test
    void otherErrors_useTheDefaultRetryRule() {
        // null = no special rule, so the normal retries (2 more tries, 1s apart) apply
        assertThat(handler.removeClassification(IllegalStateException.class)).isNull();
    }

    @Test
    void failedMessages_goToTheDeadLetterTopic() {
        ConsumerRecord<String, String> record =
                new ConsumerRecord<>(KafkaConfig.INCIDENT_EVENTS_TOPIC, 2, 15L, "7", "not json");

        TopicPartition destination =
                KafkaErrorHandlingConfig.deadLetterDestination(record, new RuntimeException("boom"));

        assertThat(destination.topic()).isEqualTo("incident-events-dlt");
        assertThat(destination.partition()).isEqualTo(-1);
    }
}
