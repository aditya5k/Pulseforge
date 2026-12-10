package com.aditya.pulseforge.ai;

/**
 * What an analyzer returns: the result plus where it came from and what it cost.
 * Token counts are null for analyzers that don't call a paid model.
 */
public record AnalyzerResponse(
        AiAnalysisResult result,
        String provider,
        String model,
        Long inputTokens,
        Long outputTokens
) {}
