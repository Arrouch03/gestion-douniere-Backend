package com.example.gestion_fil_dattente.douane.controller;

import com.example.gestion_fil_dattente.douane.model.StatutVisite;
import com.example.gestion_fil_dattente.douane.model.Visiteur;
import com.example.gestion_fil_dattente.douane.repository.VisiteurRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.example.gestion_fil_dattente.douane.service.VisiteService;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/visites")
@CrossOrigin("*") // Pour permettre la connexion avec React
public class VisiteController {

    @Autowired
    private VisiteService visiteService;
    @Autowired // <--- AJOUTE CETTE LIGNE
    private VisiteurRepository visiteurRepository;

    // Utilisé par le visiteur sur la borne
    @PostMapping("/demande")
    public Visiteur soumettreDemande(@RequestBody Visiteur visiteur) {
        return visiteService.creerDemande(visiteur);
    }

    // Utilisé par l'admin sur le tableau de bord
    @GetMapping("/statut/{statut}")
    public List<Visiteur> listerParStatut(@PathVariable StatutVisite statut) {
        return visiteService.getVisitesParStatut(statut);
    }

    @PutMapping("/{id}/accepter")
    public Visiteur accepterVisite(@PathVariable Long id) {
        return visiteService.modifierStatut(id, StatutVisite.ACCEPTEE);
    }

    @PutMapping("/{id}/refuser")
    public Visiteur refuserVisite(@PathVariable Long id) {
        return visiteService.modifierStatut(id, StatutVisite.REFUSEE);
    }
    @GetMapping("/stats")
    public Map<String, Long> getStats() {
        Map<String, Long> stats = new HashMap<>();
        stats.put("enAttente", visiteurRepository.countByStatut(StatutVisite.EN_ATTENTE));
        stats.put("acceptees", visiteurRepository.countByStatut(StatutVisite.ACCEPTEE));
        stats.put("refusees", visiteurRepository.countByStatut(StatutVisite.REFUSEE));
        return stats;
    }
}