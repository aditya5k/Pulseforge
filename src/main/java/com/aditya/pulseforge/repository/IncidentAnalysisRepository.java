package com.aditya.pulseforge.repository;

import com.aditya.pulseforge.entity.IncidentAnalysis;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface IncidentAnalysisRepository extends JpaRepository<IncidentAnalysis, Integer> {

    Optional<IncidentAnalysis> findByIncident_Id(Integer incidentId);

    boolean existsByIncident_Id(Integer incidentId);
}
