package com.example.gestion_fil_dattente.douane.service;

import com.example.gestion_fil_dattente.douane.model.StatutVisite;
import com.example.gestion_fil_dattente.douane.model.Visiteur;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.gestion_fil_dattente.douane.repository.VisiteurRepository;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class VisiteService {
    @Autowired
    private VisiteurRepository visiteurRepository;

    public Visiteur creerDemande(Visiteur visiteur) {
        visiteur.setDateDemande(LocalDateTime.now());
        visiteur.setStatut(StatutVisite.EN_ATTENTE);
        return visiteurRepository.save(visiteur);
    }

    public List<Visiteur> getVisitesParStatut(StatutVisite statut) {
        return visiteurRepository.findByStatut(statut);
    }

    public Visiteur modifierStatut(Long id, StatutVisite nouveauStatut) {
        Visiteur v = visiteurRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Visiteur non trouvé"));
        v.setStatut(nouveauStatut);
        return visiteurRepository.save(v);
    }
}