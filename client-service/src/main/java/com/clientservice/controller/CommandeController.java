package com.clientservice.controller;

import com.clientservice.entity.Commande;
import com.clientservice.service.CommandeService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/client/commandes")
public class CommandeController {

    private final CommandeService commandeService;

    public CommandeController(CommandeService commandeService) {
        this.commandeService = commandeService;
    }

    // ✅ Valider un panier en commande
    @PostMapping("/{panierId}/valider")
    public ResponseEntity<?> validerPanier(@PathVariable Long panierId,
                                           Authentication auth,
                                           @RequestHeader("Authorization") String authHeader) {
        Commande commande = commandeService.validerPanier(panierId, auth.getName(), authHeader);
        return new ResponseEntity<>(commande, HttpStatus.CREATED);
    }


    // ✅ Récupérer une commande sécurisée
    @GetMapping("/{commandeId}")
    public ResponseEntity<?> getCommande(@PathVariable Long commandeId, Authentication auth) {
        Commande commande = commandeService.getCommande(commandeId);
        if (!commande.getClientUsername().equals(auth.getName())) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body("❌ Cette commande ne vous appartient pas.");
        }
        return ResponseEntity.ok(commande);
    }

    // ✅ Liste des commandes de l'utilisateur connecté
    @GetMapping("/mes")
    public ResponseEntity<List<Commande>> getCommandesByClient(Authentication auth) {
        return ResponseEntity.ok(commandeService.getCommandesByClient(auth.getName()));
    }
}
