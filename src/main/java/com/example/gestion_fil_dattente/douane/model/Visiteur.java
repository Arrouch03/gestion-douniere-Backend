package com.example.gestion_fil_dattente.douane.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Visiteur {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nom;
    private String prenom;
    private String numeroCarte;
    private String societe;
    private String raison;
    private LocalDateTime dateDemande;

    @Enumerated(EnumType.STRING)
    private StatutVisite statut = StatutVisite.EN_ATTENTE;
}
