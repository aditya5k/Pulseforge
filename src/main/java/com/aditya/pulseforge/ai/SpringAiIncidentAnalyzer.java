package com.aditya.pulseforge.ai;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.ResponseEntity;
import org.springframework.ai.chat.metadata.ChatResponseMetadata;
import org.springframework.ai.chat.metadata.Usage;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

/**
 * Analyzer built on Spring AI's ChatClient.
 *
 * Spring AI is to AI models what Spring Data is to databases: one API (ChatClient) for many
 * providers. This class never mentions Ollama or Claude. Which model answers is decided only
 * by the property spring.ai.model.chat ("ollama" = free and local, "anthropic" = Claude).
 *
 * Only created when app.ai.provider=spring-ai.
 */
@Component
@ConditionalOnProperty(name = "app.ai.provider", havingValue = "spring-ai")
public class SpringAiIncidentAnalyzer implements IncidentAnalyzer {

    private final ChatClient chatClient;
    private final String chatProvider;

    // Spring Boot auto-configures a ChatClient.Builder for the selected ChatModel
    public SpringAiIncidentAnalyzer(ChatClient.Builder builder,
                                    @Value("${spring.ai.model.chat:ollama}") String chatProvider) {
        this.chatClient = builder
                .defaultSystem(IncidentPrompts.SYSTEM_PROMPT)   // the rules, sent with every request
                .build();
        this.chatProvider = chatProvider;
    }

    @Override
    public AnalyzerResponse analyze(AnalysisInput input) {
        ResponseEntity<ChatResponse, AiAnalysisResult> response;
        try {
            response = chatClient.prompt()
                    .user(IncidentPrompts.userPrompt(input))
                    .call()
                    // Structured output: Spring AI adds JSON-format instructions to the prompt,
                    // then converts the model's JSON reply into our Java record.
                    .responseEntity(AiAnalysisResult.class);
        } catch (RuntimeException e) {
            // e.g. Ollama not running, model not downloaded, or the reply wasn't valid JSON
            throw new AiAnalysisException("Spring AI call failed: " + e.getMessage(), e);
        }

        AiAnalysisResult result = response.entity();
        if (result == null || result.summary() == null || result.suggestedSeverity() == null) {
            // Small local models sometimes skip fields; don't save a half-empty analysis as COMPLETED
            throw new AiAnalysisException("Model returned an incomplete analysis");
        }

        ChatResponseMetadata metadata = response.response() == null ? null : response.response().getMetadata();
        Usage usage = metadata == null ? null : metadata.getUsage();
        String model = metadata == null || metadata.getModel() == null || metadata.getModel().isBlank()
                ? "unknown" : metadata.getModel();

        return new AnalyzerResponse(
                result,
                "spring-ai/" + chatProvider,   // e.g. "spring-ai/ollama"
                model,
                usage == null ? null : toLong(usage.getPromptTokens()),
                usage == null ? null : toLong(usage.getCompletionTokens()));
    }

    private static Long toLong(Integer value) {
        return value == null ? null : value.longValue();
    }
}
