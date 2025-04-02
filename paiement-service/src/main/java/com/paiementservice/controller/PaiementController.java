package com.paiementservice.controller;

import com.paiementservice.entity.Paiement;
import com.paiementservice.service.PaiementService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/paiement")
public class PaiementController {

    private final PaiementService paiementService;

    public PaiementController(PaiementService paiementService) {
        this.paiementService = paiementService;
    }

    // 🔐 Effectuer un paiement sécurisé
    @PostMapping
    public ResponseEntity<String> effectuerPaiement(@RequestBody Paiement paiement, Authentication auth) {
        String resultat = paiementService.traiterPaiement(paiement, auth.getName());
        return new ResponseEntity<>(resultat, HttpStatus.OK);
    }

    // 🔐 Lister les paiements du client connecté
    @GetMapping("/mes")
    public ResponseEntity<List<Paiement>> mesPaiements(Authentication auth) {
        List<Paiement> paiements = paiementService.getPaiementsPourClient(auth.getName());
        return ResponseEntity.ok(paiements);
    }
}
