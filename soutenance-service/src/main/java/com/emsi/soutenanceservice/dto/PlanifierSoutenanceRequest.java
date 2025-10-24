package com.emsi.soutenanceservice.dto;

import lombok.Data;

import java.time.LocalDate;

@Data
public class PlanifierSoutenanceRequest {
    private LocalDate dateSoutenance;
    private String jury;
}