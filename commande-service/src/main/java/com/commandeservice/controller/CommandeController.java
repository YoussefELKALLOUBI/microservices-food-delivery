
package com.commandeservice.controller;

import com.commandeservice.entity.Commande;
import com.commandeservice.service.CommandeService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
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
    public ResponseEntity<Commande> validerPanier(@PathVariable Long panierId) {
        Commande commande = commandeService.validerPanier(panierId);
        return new ResponseEntity<>(commande, HttpStatus.CREATED);
    }

    @GetMapping("/{commandeId}")
    public ResponseEntity<Commande> getCommande(@PathVariable Long commandeId) {
        return new ResponseEntity<>(commandeService.getCommande(commandeId), HttpStatus.OK);
    }

    @GetMapping("/client/{clientId}")
    public ResponseEntity<List<Commande>> getCommandesByClient(@PathVariable Long clientId) {
        return new ResponseEntity<>(commandeService.getCommandesByClient(clientId), HttpStatus.OK);
    }
}
