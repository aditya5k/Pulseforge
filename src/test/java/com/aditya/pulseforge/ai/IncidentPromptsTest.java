package com.aditya.pulseforge.ai;

import com.aditya.pulseforge.enums.IncidentSeverity;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class IncidentPromptsTest {

    private final AnalysisInput input = new AnalysisInput(
            6, "Checkout failing for all users", "HTTP 500 on /checkout after a deployment",
            IncidentSeverity.LOW, "PRODUCTION", "payment-service");

    @Test
    void userPrompt_doesNotShowReportedSeverity_toAvoidAnchoring() {
        String prompt = IncidentPrompts.userPrompt(input);

        assertThat(prompt).doesNotContainIgnoringCase("severity");
        assertThat(prompt).doesNotContain("LOW");
        assertThat(prompt).contains("Checkout failing for all users", "PRODUCTION", "payment-service");
    }

    @Test
    void systemPrompt_hasSeverityRubric() {
        assertThat(IncidentPrompts.SYSTEM_PROMPT)
                .contains("CRITICAL:", "HIGH:", "MEDIUM:", "LOW:")
                .contains("Decide the severity yourself");
    }
}
