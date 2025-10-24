package com.emsi.soutenanceservice.service;

import com.emsi.soutenanceservice.dto.*;
import com.emsi.soutenanceservice.entity.Soutenance;
import com.emsi.soutenanceservice.entity.StatutSoutenance;
import com.emsi.soutenanceservice.repository.SoutenanceRepository;
import com.emsi.soutenanceservice.dto.SoutenanceDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class SoutenanceService {

    private final SoutenanceRepository repository;

    public List<SoutenanceDTO> getAll() {
        return repository.findAll().stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    public SoutenanceDTO getById(Long id) {
        return repository.findById(id)
                .map(this::toDTO)
                .orElseThrow(() -> new RuntimeException("Soutenance non trouvée"));
    }

    public SoutenanceDTO create(SoutenanceRequest request) {
        // TODO : vérifier prérequis (appel user-service)
        Soutenance s = Soutenance.builder()
                .doctorantId(request.getDoctorantId())
                .sujet(request.getSujet())
                .manuscritUrl(request.getManuscritUrl())
                .nbArticles(request.getNbArticles())
                .heuresFormation(request.getHeuresFormation())
                .statut(StatutSoutenance.EN_ATTENTE)
                .build();
        return toDTO(repository.save(s));
    }

    public SoutenanceDTO valider(Long id) {
        Soutenance s = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Soutenance non trouvée"));
        s.setStatut(StatutSoutenance.VALIDEE);
        return toDTO(repository.save(s));
    }

    public SoutenanceDTO planifier(Long id, PlanifierSoutenanceRequest request) {
        Soutenance s = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Soutenance non trouvée"));
        s.setDateSoutenance(request.getDateSoutenance());
        s.setJury(request.getJury());
        s.setStatut(StatutSoutenance.PLANIFIEE);
        return toDTO(repository.save(s));
    }

    private SoutenanceDTO toDTO(Soutenance s) {
        SoutenanceDTO dto = new SoutenanceDTO();
        dto.setId(s.getId());
        dto.setDoctorantId(s.getDoctorantId());
        dto.setSujet(s.getSujet());
        dto.setNbArticles(s.getNbArticles());
        dto.setHeuresFormation(s.getHeuresFormation());
        dto.setStatut(s.getStatut().name());
        dto.setDateSoutenance(s.getDateSoutenance());
        dto.setJury(s.getJury());
        return dto;
    }
}