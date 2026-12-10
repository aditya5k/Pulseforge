package com.aditya.pulseforge.ai;

import com.aditya.pulseforge.enums.IncidentSeverity;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class FakeIncidentAnalyzerTest {

    private final FakeIncidentAnalyzer analyzer = new FakeIncidentAnalyzer();

    @Test
    void paymentOutage_isSuggestedAsCritical() {
        AnalysisInput input = new AnalysisInput(1, "Payment gateway down",
                "All checkout requests fail with 500", IncidentSeverity.LOW, "PRODUCTION", "payment-service");

        AnalyzerResponse response = analyzer.analyze(input);

        assertThat(response.result().suggestedSeverity()).isEqualTo(IncidentSeverity.CRITICAL);
        assertThat(response.result().suggestedSteps()).isNotEmpty();
        assertThat(response.provider()).isEqualTo("fake");
        assertThat(response.inputTokens()).isNull();   // no paid model, no tokens
    }

    @Test
    void databaseProblem_getsDatabaseRootCauseAndSteps() {
        AnalysisInput input = new AnalysisInput(2, "Orders slow",
                "DB connection pool exhausted", IncidentSeverity.MEDIUM, "PRODUCTION", "order-service");

        AiAnalysisResult result = analyzer.analyze(input).result();

        assertThat(result.probableRootCause()).containsIgnoringCase("connection");
        assertThat(result.suggestedSteps().get(0)).containsIgnoringCase("connection pool");
    }

    @Test
    void vagueIncident_keepsReportedSeverity() {
        AnalysisInput input = new AnalysisInput(3, "Weird banner",
                "Banner colour looks off", IncidentSeverity.LOW, "STAGING", "web-app");

        assertThat(analyzer.analyze(input).result().suggestedSeverity()).isEqualTo(IncidentSeverity.LOW);
    }
}
