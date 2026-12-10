package com.aditya.pulseforge.ai;

/**
 * Anything that can analyze an incident.
 * The rest of PulseForge depends only on this interface, never on a vendor SDK
 * (Dependency Inversion + Strategy pattern). The implementation is chosen by app.ai.provider.
 */
public interface IncidentAnalyzer {

    AnalyzerResponse analyze(AnalysisInput input);
}
