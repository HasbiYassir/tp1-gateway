package com.emsi.soutenanceservice.repository;

import com.emsi.soutenanceservice.entity.Soutenance;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface SoutenanceRepository extends JpaRepository<Soutenance, Long> {
    List<Soutenance> findByDoctorantId(Long doctorantId);
    Optional<Soutenance> findByIdAndDoctorantId(Long id, Long doctorantId);
}