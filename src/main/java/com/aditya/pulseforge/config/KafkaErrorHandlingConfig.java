package com.aditya.pulseforge.config;

import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.apache.kafka.common.TopicPartition;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.core.KafkaOperations;
import org.springframework.kafka.listener.DeadLetterPublishingRecoverer;
import org.springframework.kafka.listener.DefaultErrorHandler;
import org.springframework.util.backoff.FixedBackOff;
import tools.jackson.core.JacksonException;

/**
 * What happens when a @KafkaListener throws.
 *
 * Without this, Spring Kafka retries a failing message 10 times with no wait,
 * then logs it and skips it: the message is lost, and the logs fill with red errors.
 *
 * With this:
 *  1. Retry up to 2 more times, 1 second apart (fixes temporary problems, e.g. DB blip).
 *  2. Still failing? Publish the message to "incident-events-dlt" (dead-letter topic),
 *     then move on. The message is kept, so we can inspect it or replay it later.
 *  3. Bad JSON can never succeed, so it skips the retries and goes to the DLT at once.
 *
 * Spring Boot picks up this CommonErrorHandler bean and uses it for every @KafkaListener.
 */
@Configuration
public class KafkaErrorHandlingConfig {

    private static final Logger log = LoggerFactory.getLogger(KafkaErrorHandlingConfig.class);

    static final long RETRY_INTERVAL_MS = 1000L;
    static final long MAX_RETRIES = 2L;

    @Bean
    public DefaultErrorHandler kafkaErrorHandler(KafkaOperations<String, String> kafkaTemplate) {

        DeadLetterPublishingRecoverer recoverer = new DeadLetterPublishingRecoverer(
                kafkaTemplate, KafkaErrorHandlingConfig::deadLetterDestination);

        DefaultErrorHandler handler = new DefaultErrorHandler(
                recoverer, new FixedBackOff(RETRY_INTERVAL_MS, MAX_RETRIES));

        // A "poison message" (not valid JSON) fails the same way every time: don't retry it
        handler.addNotRetryableExceptions(JacksonException.class);

        handler.setRetryListeners((record, ex, attempt) ->
                log.warn("Retry {} for message at {}-{}@{}: {}",
                        attempt, record.topic(), record.partition(), record.offset(), ex.getMessage()));

        return handler;
    }

    // Every failed message goes to the DLT. Partition -1 = let Kafka choose.
    static TopicPartition deadLetterDestination(ConsumerRecord<?, ?> record, Exception ex) {
        return new TopicPartition(KafkaConfig.INCIDENT_EVENTS_DLT, -1);
    }
}
