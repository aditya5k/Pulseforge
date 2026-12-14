package com.aditya.pulseforge.ai;

import com.aditya.pulseforge.enums.IncidentSeverity;
import com.fasterxml.jackson.annotation.JsonPropertyDescription;

import java.util.List;

/**
 * The structured answer we want from the AI.
 * Spring AI turns this record into a JSON schema, tells the model to answer in that shape,
 * then converts the reply back into this record. The descriptions guide the model.
 */
public record AiAnalysisResult(
        @JsonPropertyDescription("One-sentence summary of the incident")
        String summary,

        @JsonPropertyDescription("Most likely root cause, based only on the incident details")
        String probableRootCause,

        @JsonPropertyDescription("3 to 5 concrete first steps an on-call engineer should take, in order")
        List<String> suggestedSteps,

        @JsonPropertyDescription("The severity the incident appears to deserve")
        IncidentSeverity suggestedSeverity
) {}
