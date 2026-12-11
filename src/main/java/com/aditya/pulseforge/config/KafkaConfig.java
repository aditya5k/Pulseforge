package com.aditya.pulseforge.config;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;

@Configuration
public class KafkaConfig {

    public static final String INCIDENT_EVENTS_TOPIC = "incident-events";

    // "Parking lot" for messages that keep failing, so they don't block the main topic
    public static final String INCIDENT_EVENTS_DLT = "incident-events-dlt";

    @Bean
    public NewTopic incidentEventsTopic() {
        return TopicBuilder.name(INCIDENT_EVENTS_TOPIC)
                .partitions(3)
                .replicas(1)
                .build();
    }

    @Bean
    public NewTopic incidentEventsDeadLetterTopic() {
        return TopicBuilder.name(INCIDENT_EVENTS_DLT)
                .partitions(1)
                .replicas(1)
                .build();
    }
}
