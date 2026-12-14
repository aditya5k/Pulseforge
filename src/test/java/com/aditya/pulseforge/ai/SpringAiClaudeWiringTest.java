package com.aditya.pulseforge.ai;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Starts the whole app with AI_PROVIDER=spring-ai and Claude (Anthropic) selected,
 * to prove Spring Boot wires everything (ChatModel → ChatClient.Builder → our analyzer).
 * Nothing calls Claude here: a dummy key is enough to create the beans.
 */
@SpringBootTest(properties = {
        "app.ai.provider=spring-ai",
        "spring.ai.model.chat=anthropic",
        "spring.ai.anthropic.api-key=test-key-not-real"
})
class SpringAiClaudeWiringTest {

    @Autowired
    private IncidentAnalyzer analyzer;

    @Test
    void claudeThroughSpringAi_usesSameAnalyzer() {
        assertThat(analyzer).isInstanceOf(SpringAiIncidentAnalyzer.class);
    }
}
