package com.emsi.soutenanceservice.dto;

import lombok.Data;

import java.time.LocalDate;

@Data
public class SoutenanceDTO {
    private Long id;
    private Long doctorantId;
    private String sujet;
    private Integer nbArticles;
    private Integer heuresFormation;
    private String statut;
    private LocalDate dateSoutenance;
    private String jury;
}