package com.aditya.pulseforge.service;

import com.aditya.pulseforge.entity.Incident;
import com.aditya.pulseforge.entity.MonitoredService;
import com.aditya.pulseforge.entity.User;
import com.aditya.pulseforge.enums.IncidentSeverity;
import com.aditya.pulseforge.enums.IncidentStatus;
import com.aditya.pulseforge.enums.UserRole;
import com.aditya.pulseforge.repository.IncidentAnalysisRepository;
import com.aditya.pulseforge.repository.IncidentRepository;
import com.aditya.pulseforge.repository.MonitoredServiceRepository;
import com.aditya.pulseforge.repository.UserRepository;
import com.jayway.jsonpath.JsonPath;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/**
 * Full flow with the free fake analyzer and H2: analyze -> save -> GET endpoint.
 * (Kafka is not started in tests, so we call the service the way the consumer does.)
 */
@SpringBootTest
@AutoConfigureMockMvc
@Transactional
class IncidentAnalysisIntegrationTest {

    @Autowired private MockMvc mockMvc;
    @Autowired private IncidentAnalysisService analysisService;
    @Autowired private IncidentRepository incidentRepository;
    @Autowired private IncidentAnalysisRepository analysisRepository;
    @Autowired private MonitoredServiceRepository serviceRepository;
    @Autowired private UserRepository userRepository;
    @Autowired private PasswordEncoder passwordEncoder;

    private Integer createIncident(String title, IncidentSeverity severity) {
        MonitoredService ms = new MonitoredService();
        ms.setName("payment-service");
        ms.setEnvironment("PRODUCTION");
        serviceRepository.save(ms);

        Incident incident = new Incident();
        incident.setTitle(title);
        incident.setDescription("Checkout requests failing");
        incident.setSeverity(severity);
        incident.setStatus(IncidentStatus.OPEN);
        incident.setEnvironment("PRODUCTION");
        incident.setStartedAt(LocalDateTime.now());
        incident.setService(ms);
        return incidentRepository.save(incident).getId();
    }

    private String viewerToken() throws Exception {
        User user = new User();
        user.setName("Viewer");
        user.setEmail("viewer-ai@test.com");
        user.setPassword(passwordEncoder.encode("Test@12345"));
        user.setRole(UserRole.VIEWER);
        userRepository.save(user);

        String body = mockMvc.perform(post("/api/auth/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                { "email": "viewer-ai@test.com", "password": "Test@12345" }
                                """))
                .andReturn().getResponse().getContentAsString();
        return JsonPath.read(body, "$.accessToken");
    }

    @Test
    void analyzedIncident_isReturnedByEndpoint() throws Exception {
        Integer id = createIncident("Payment gateway down", IncidentSeverity.LOW);

        analysisService.analyzeIncident(id);
        analysisService.analyzeIncident(id);   // duplicate Kafka delivery -> ignored

        assertThat(analysisRepository.count()).isEqualTo(1);

        mockMvc.perform(get("/api/incidents/{id}/analysis", id)
                        .header("Authorization", "Bearer " + viewerToken()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("COMPLETED"))
                .andExpect(jsonPath("$.provider").value("fake"))
                .andExpect(jsonPath("$.suggestedSeverity").value("CRITICAL"))
                .andExpect(jsonPath("$.severityMismatch").value(true))
                .andExpect(jsonPath("$.suggestedSteps").isArray());
    }

    @Test
    void incidentWithoutAnalysis_returns404() throws Exception {
        Integer id = createIncident("Minor glitch", IncidentSeverity.LOW);

        mockMvc.perform(get("/api/incidents/{id}/analysis", id)
                        .header("Authorization", "Bearer " + viewerToken()))
                .andExpect(status().isNotFound());
    }

    @Test
    void analysisEndpoint_requiresLogin() throws Exception {
        mockMvc.perform(get("/api/incidents/1/analysis"))
                .andExpect(status().isUnauthorized());
    }
}
