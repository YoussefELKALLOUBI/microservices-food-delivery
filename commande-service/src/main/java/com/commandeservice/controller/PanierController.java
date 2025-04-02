package com.commandeservice.controller;

import com.commandeservice.entity.Panier;
import com.commandeservice.entity.PlatDansPanier;
import com.commandeservice.service.PanierService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/panier")
public class PanierController {

    private final PanierService panierService;

    public PanierController(PanierService panierService) {
        this.panierService = panierService;
    }

    // ✅ Créer un panier lié à l'utilisateur connecté
    @PostMapping
    public ResponseEntity<Panier> createPanier(Authentication auth) {
        Panier panier = panierService.createPanier(auth.getName());
        return new ResponseEntity<>(panier, HttpStatus.CREATED);
    }

    // ✅ Ajouter un plat dans un panier si le client est autorisé
    @PostMapping("/{panierId}/plats")
    public ResponseEntity<?> addPlatToPanier(@PathVariable Long panierId, @RequestBody PlatDansPanier plat, Authentication auth) {
        Panier panier = panierService.getPanier(panierId);
        if (!panier.getClientUsername().equals(auth.getName())) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body("❌ Ce panier ne vous appartient pas.");
        }

        Panier updated = panierService.addPlatToPanier(panierId, plat);
        return new ResponseEntity<>(updated, HttpStatus.OK);
    }

    // ✅ Voir son propre panier
    @GetMapping("/{panierId}")
    public ResponseEntity<?> getPanier(@PathVariable Long panierId, Authentication auth) {
        Panier panier = panierService.getPanier(panierId);
        if (!panier.getClientUsername().equals(auth.getName())) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body("❌ Ce panier ne vous appartient pas.");
        }
        return ResponseEntity.ok(panier);
    }
}
