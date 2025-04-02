package com.livraisonservice.controller;

import com.livraisonservice.entity.Livraison;
import com.livraisonservice.service.LivraisonService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/livraisons")
public class LivraisonController {

    private final LivraisonService livraisonService;

    public LivraisonController(LivraisonService livraisonService) {
        this.livraisonService = livraisonService;
    }

    // Voir les commandes prêtes (non affectées à un livreur)
    @GetMapping("/pretes")
    public ResponseEntity<List<Livraison>> getCommandesPretes() {
        return new ResponseEntity<>(livraisonService.getCommandesPretes(), HttpStatus.OK);
    }

    // Le livreur accepte une livraison (assignation)
    @PutMapping("/{livraisonId}/accepter")
    public ResponseEntity<?> accepterLivraison(@PathVariable Long livraisonId, Authentication auth) {
        Livraison livraison = livraisonService.accepterLivraison(livraisonId, auth.getName());
        return new ResponseEntity<>(livraison, HttpStatus.OK);
    }

    // Le livreur valide une livraison (la marque comme livrée)
    @PutMapping("/{livraisonId}/livree")
    public ResponseEntity<?> validerLivraison(@PathVariable Long livraisonId, Authentication auth) {
        Livraison livraison = livraisonService.validerLivraison(livraisonId, auth.getName());
        return new ResponseEntity<>(livraison, HttpStatus.OK);
    }

    // Liste des livraisons du livreur connecté
    @GetMapping("/mes-livraisons")
    public ResponseEntity<List<Livraison>> mesLivraisons(Authentication auth) {
        List<Livraison> livraisons = livraisonService.getLivraisonsPourLivreur(auth.getName());
        return ResponseEntity.ok(livraisons);
    }
}
