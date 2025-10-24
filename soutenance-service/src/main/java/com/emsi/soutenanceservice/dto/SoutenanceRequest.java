package com.emsi.soutenanceservice.dto;

import lombok.Data;

@Data
public class SoutenanceRequest {
    private Long doctorantId;
    private String sujet;
    private String manuscritUrl;
    private Integer nbArticles;
    private Integer heuresFormation;
}