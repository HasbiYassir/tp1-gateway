package com.emsi.soutenanceservice.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Soutenance {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long doctorantId;
    private String sujet;
    private String manuscritUrl;

    private Integer nbArticles;
    private Integer heuresFormation;

    @Enumerated(EnumType.STRING)
    private StatutSoutenance statut;

    private LocalDate dateSoutenance;
    private String jury; // JSON ou liste sérialisée
}