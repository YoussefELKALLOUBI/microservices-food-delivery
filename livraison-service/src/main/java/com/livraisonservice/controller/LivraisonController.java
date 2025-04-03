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

    @GetMapping("/alivrer")
    public ResponseEntity<List<Livraison>> getCommandesALivrer() {
        return new ResponseEntity<>(livraisonService.getCommandesALivrer(), HttpStatus.OK);
    }

    // Le livreur accepte une livraison (assignation)
    @PutMapping("/{commandeId}/accepter")
    public ResponseEntity<?> accepterLivraison(@PathVariable Long commandeId, Authentication auth) {
        Livraison livraison = livraisonService.accepterLivraison(commandeId, auth.getName());
        return new ResponseEntity<>(livraison, HttpStatus.OK);
    }

    @PutMapping("/{commandeId}/arrivee")
    public ResponseEntity<Livraison> validerLivraison(@PathVariable Long commandeId) {
        String livreurUsername = "";
        return new ResponseEntity<>(livraisonService.validerLivraison(commandeId, livreurUsername), HttpStatus.OK);
    }// TO DO

    // Liste des livraisons du livreur connecté
    @GetMapping("/mes-livraisons")
    public ResponseEntity<List<Livraison>> mesLivraisons(Authentication auth) {
        List<Livraison> livraisons = livraisonService.getLivraisonsPourLivreur(auth.getName());
        return ResponseEntity.ok(livraisons);
    }
}
