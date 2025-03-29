package com.commandeservice.controller;

import com.commandeservice.entity.Panier;
import com.commandeservice.entity.PlatDansPanier;
import com.commandeservice.service.PanierService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/panier")
public class PanierController {

    private final PanierService panierService;

    public PanierController(PanierService panierService) {
        this.panierService = panierService;
    }

    // 1️⃣ Créer un panier
    @PostMapping("/{clientId}")
    public ResponseEntity<Panier> createPanier(@PathVariable Long clientId) {
        Panier panier = panierService.createPanier(clientId);
        return new ResponseEntity<>(panier, HttpStatus.CREATED);
    }

    // 2️⃣ Ajouter un plat au panier
    @PostMapping("/{panierId}/plats")
    public ResponseEntity<Panier> addPlatToPanier(@PathVariable Long panierId, @RequestBody PlatDansPanier plat) {
        Panier panier = panierService.addPlatToPanier(panierId, plat);
        return new ResponseEntity<>(panier, HttpStatus.OK);
    }

    // 3️⃣ Voir le panier
    @GetMapping("/{panierId}")
    public ResponseEntity<Panier> getPanier(@PathVariable Long panierId) {
        Panier panier = panierService.getPanier(panierId);
        return new ResponseEntity<>(panier, HttpStatus.OK);
    }
}
