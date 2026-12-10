package com.aditya.pulseforge.entity;

import com.aditya.pulseforge.enums.AnalysisStatus;
import com.aditya.pulseforge.enums.IncidentSeverity;
import jakarta.persistence.*;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import java.time.LocalDateTime;

@Entity
@Table(name = "incident_analyses")
public class IncidentAnalysis {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    // One analysis per incident. unique = true also protects against duplicate Kafka deliveries.
    // ON DELETE CASCADE: deleting an incident deletes its analysis in the database.
    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "incident_id", nullable = false, unique = true)
    @OnDelete(action = OnDeleteAction.CASCADE)
    private Incident incident;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private AnalysisStatus status;

    @Column(length = 500)
    private String summary;

    @Column(length = 2000)
    private String probableRootCause;

    // Steps stored as one text column, one step per line (simple; no extra table).
    @Column(columnDefinition = "TEXT")
    private String suggestedSteps;

    @Enumerated(EnumType.STRING)
    private IncidentSeverity suggestedSeverity;

    private boolean severityMismatch;

    @Column(nullable = false)
    private String provider;

    private String model;

    private Long inputTokens;

    private Long outputTokens;

    @Column(length = 1000)
    private String errorMessage;

    private LocalDateTime createdAt;

    public IncidentAnalysis() {
    }

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public Incident getIncident() { return incident; }
    public void setIncident(Incident incident) { this.incident = incident; }

    public AnalysisStatus getStatus() { return status; }
    public void setStatus(AnalysisStatus status) { this.status = status; }

    public String getSummary() { return summary; }
    public void setSummary(String summary) { this.summary = summary; }

    public String getProbableRootCause() { return probableRootCause; }
    public void setProbableRootCause(String probableRootCause) { this.probableRootCause = probableRootCause; }

    public String getSuggestedSteps() { return suggestedSteps; }
    public void setSuggestedSteps(String suggestedSteps) { this.suggestedSteps = suggestedSteps; }

    public IncidentSeverity getSuggestedSeverity() { return suggestedSeverity; }
    public void setSuggestedSeverity(IncidentSeverity suggestedSeverity) { this.suggestedSeverity = suggestedSeverity; }

    public boolean isSeverityMismatch() { return severityMismatch; }
    public void setSeverityMismatch(boolean severityMismatch) { this.severityMismatch = severityMismatch; }

    public String getProvider() { return provider; }
    public void setProvider(String provider) { this.provider = provider; }

    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }

    public Long getInputTokens() { return inputTokens; }
    public void setInputTokens(Long inputTokens) { this.inputTokens = inputTokens; }

    public Long getOutputTokens() { return outputTokens; }
    public void setOutputTokens(Long outputTokens) { this.outputTokens = outputTokens; }

    public String getErrorMessage() { return errorMessage; }
    public void setErrorMessage(String errorMessage) { this.errorMessage = errorMessage; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}
