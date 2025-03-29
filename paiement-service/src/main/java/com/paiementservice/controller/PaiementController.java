package com.paiementservice.controller;

import com.paiementservice.entity.Paiement;
import com.paiementservice.service.PaiementService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/paiement")
public class PaiementController {

    private final PaiementService paiementService;

    public PaiementController(PaiementService paiementService) {
        this.paiementService = paiementService;
    }

    @PostMapping
    public ResponseEntity<String> effectuerPaiement(@RequestBody Paiement paiement) {
        String resultat = paiementService.traiterPaiement(paiement);
        return new ResponseEntity<>(resultat, HttpStatus.OK);
    }
}
