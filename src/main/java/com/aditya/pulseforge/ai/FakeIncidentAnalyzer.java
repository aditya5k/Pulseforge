package com.aditya.pulseforge.ai;

import com.aditya.pulseforge.enums.IncidentSeverity;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Locale;

/**
 * Free, offline analyzer based on simple keyword rules.
 * Used by default, in tests, and by anyone running PulseForge without an API key.
 */
@Component
@ConditionalOnProperty(name = "app.ai.provider", havingValue = "fake", matchIfMissing = true)
public class FakeIncidentAnalyzer implements IncidentAnalyzer {

    @Override
    public AnalyzerResponse analyze(AnalysisInput input) {
        String text = (nullToEmpty(input.title()) + " " + nullToEmpty(input.description()))
                .toLowerCase(Locale.ROOT);

        AiAnalysisResult result = new AiAnalysisResult(
                "[Rule-based] " + input.title() + " on " + input.serviceName()
                        + " (" + input.environment() + ")",
                guessRootCause(text),
                guessSteps(text),
                guessSeverity(text, input.reportedSeverity())
        );

        return new AnalyzerResponse(result, "fake", "keyword-rules-v1", null, null);
    }

    private String guessRootCause(String text) {
        if (containsAny(text, "timeout", "timed out", "slow", "latency")) {
            return "Slow downstream dependency or exhausted connection/thread pool.";
        }
        if (containsAny(text, "database", "db", "sql", "deadlock", "connection pool")) {
            return "Database problem: connection limits, locks or a slow query.";
        }
        if (containsAny(text, "memory", "oom", "outofmemory", "heap")) {
            return "Memory leak or heap too small, leading to GC pressure or crashes.";
        }
        if (containsAny(text, "login", "auth", "token", "401", "403")) {
            return "Authentication/authorization issue: expired keys, misconfiguration or identity provider outage.";
        }
        if (containsAny(text, "500", "error", "exception", "failing", "fail")) {
            return "Unhandled exception, often introduced by a recent deployment or config change.";
        }
        return "Not enough detail to guess a root cause; start with recent changes and error logs.";
    }

    private List<String> guessSteps(String text) {
        if (containsAny(text, "database", "db", "sql", "deadlock", "connection pool")) {
            return List.of(
                    "Check DB connection pool usage and active connections.",
                    "Look for slow queries and locks in the database.",
                    "Check whether a recent deployment changed queries or migrations.");
        }
        return List.of(
                "Check error logs and dashboards for the affected service around the start time.",
                "Check deployments or config changes made shortly before the incident.",
                "Check the health of the service's dependencies (DB, cache, downstream APIs).",
                "Roll back the most recent change if it lines up with the start time.");
    }

    private IncidentSeverity guessSeverity(String text, IncidentSeverity reported) {
        if (containsAny(text, "down", "outage", "all users", "payment", "checkout", "data loss")) {
            return IncidentSeverity.CRITICAL;
        }
        if (containsAny(text, "500", "failing", "timeout", "login")) {
            return IncidentSeverity.HIGH;
        }
        return reported != null ? reported : IncidentSeverity.MEDIUM;
    }

    private static boolean containsAny(String text, String... words) {
        for (String word : words) {
            if (text.contains(word)) {
                return true;
            }
        }
        return false;
    }

    private static String nullToEmpty(String s) {
        return s == null ? "" : s;
    }
}
