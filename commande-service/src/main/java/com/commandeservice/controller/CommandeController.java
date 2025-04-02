package com.commandeservice.controller;

import com.commandeservice.dto.ValiderCommandePaiementRequest;
import com.commandeservice.entity.Commande;
import com.commandeservice.service.CommandeService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/commandes")
public class CommandeController {

    private final CommandeService commandeService;

    public CommandeController(CommandeService commandeService) {
        this.commandeService = commandeService;
    }

    @PostMapping("/{panierId}/valider")
    public ResponseEntity<?> validerPanier(
            @PathVariable Long panierId,
            @RequestBody ValiderCommandePaiementRequest request,
            Authentication auth,
            @RequestHeader("Authorization") String authHeader
    ) {
        Commande commande = commandeService.validerPanier(
                panierId,
                auth.getName(),
                authHeader,
                request.getNumeroCarte(),
                request.getDateExpiration(),
                request.getCvc()
        );
        return new ResponseEntity<>(commande, HttpStatus.CREATED);
    }

    @GetMapping("/{commandeId}")
    public ResponseEntity<?> getCommande(@PathVariable Long commandeId, Authentication auth) {
        Commande commande = commandeService.getCommande(commandeId);
        if (!commande.getClientUsername().equals(auth.getName())) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body("❌ Cette commande ne vous appartient pas.");
        }
        return ResponseEntity.ok(commande);
    }

    @GetMapping("/mes")
    public ResponseEntity<List<Commande>> getCommandesByClient(Authentication auth) {
        return ResponseEntity.ok(commandeService.getCommandesByClient(auth.getName()));
    }
}
