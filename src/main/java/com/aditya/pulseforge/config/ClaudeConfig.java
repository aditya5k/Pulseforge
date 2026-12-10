package com.aditya.pulseforge.config;

import com.anthropic.client.AnthropicClient;
import com.anthropic.client.okhttp.AnthropicOkHttpClient;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@ConditionalOnProperty(name = "app.ai.provider", havingValue = "claude")
public class ClaudeConfig {

    // One shared client for the whole app (thread-safe, reuses HTTP connections).
    // fromEnv() reads ANTHROPIC_API_KEY, or the `ant auth login` profile.
    @Bean
    public AnthropicClient anthropicClient() {
        return AnthropicOkHttpClient.fromEnv();
    }
}
