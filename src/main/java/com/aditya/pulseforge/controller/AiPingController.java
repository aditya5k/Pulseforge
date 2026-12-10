package com.aditya.pulseforge.controller;

import com.anthropic.client.AnthropicClient;
import com.anthropic.models.messages.Message;
import com.anthropic.models.messages.MessageCreateParams;
import com.anthropic.models.messages.TextBlock;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/ai")
@ConditionalOnProperty(name = "app.ai.enabled", havingValue = "true")
public class AiPingController {

    private final AnthropicClient client;
    private final String model;

    public AiPingController(AnthropicClient client, @Value("${app.ai.model}") String model) {
        this.client = client;
        this.model = model;
    }

    @GetMapping("/ping")
    @PreAuthorize("hasRole('ADMIN')")
    public Map<String, Object> ping() {
        MessageCreateParams params = MessageCreateParams.builder()
                .model(model)
                .maxTokens(1000L)
                .addUserMessage("In one sentence: what is an incident in software operations?")
                .build();

        Message response = client.messages().create(params);

        String answer = response.content().stream()
                .flatMap(block -> block.text().stream())
                .map(TextBlock::text)
                .collect(Collectors.joining());

        return Map.of(
                "answer", answer,
                "inputTokens", response.usage().inputTokens(),
                "outputTokens", response.usage().outputTokens(),
                "stopReason", response.stopReason().map(Object::toString).orElse("none")
        );
    }
}
