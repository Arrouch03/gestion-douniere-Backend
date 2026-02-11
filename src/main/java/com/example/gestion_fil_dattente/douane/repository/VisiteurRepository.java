package com.example.gestion_fil_dattente.douane.repository;

import com.example.gestion_fil_dattente.douane.model.StatutVisite;
import com.example.gestion_fil_dattente.douane.model.Visiteur;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface VisiteurRepository extends JpaRepository<Visiteur, Long> {
    // findById est déjà là "invisiblement" grâce à JpaRepository
    List<Visiteur> findByStatut(StatutVisite statut);
    long countByStatut(StatutVisite statut);
}
