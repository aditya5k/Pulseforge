package com.aditya.pulseforge.controller;

import com.aditya.pulseforge.dto.IncidentAnalysisResponse;
import com.aditya.pulseforge.service.IncidentAnalysisService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class IncidentAnalysisController {

    private final IncidentAnalysisService analysisService;

    public IncidentAnalysisController(IncidentAnalysisService analysisService) {
        this.analysisService = analysisService;
    }

    // Any logged-in user (ADMIN, DEVELOPER, VIEWER) can read an analysis.
    @GetMapping("/api/incidents/{id}/analysis")
    public ResponseEntity<IncidentAnalysisResponse> getAnalysis(@PathVariable Integer id) {
        return ResponseEntity.ok(analysisService.getAnalysis(id));
    }
}
