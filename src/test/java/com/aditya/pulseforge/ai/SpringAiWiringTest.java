package com.aditya.pulseforge.ai;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Starts the whole app with AI_PROVIDER=spring-ai and the Ollama model selected,
 * to prove Spring Boot wires everything (ChatModel → ChatClient.Builder → our analyzer).
 * Nothing calls Ollama here: creating the beans does not need Ollama to be running.
 */
@SpringBootTest(properties = {
        "app.ai.provider=spring-ai",
        "spring.ai.model.chat=ollama"
})
class SpringAiWiringTest {

    @Autowired
    private IncidentAnalyzer analyzer;

    @Test
    void springAiProvider_usesSpringAiAnalyzer() {
        assertThat(analyzer).isInstanceOf(SpringAiIncidentAnalyzer.class);
    }
}
