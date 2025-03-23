package fr.univ.miage.restaurants.controller;
import fr.univ.miage.restaurants.entity.Commande;
import fr.univ.miage.restaurants.service.CommandeService;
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

    @GetMapping("/all")
    public List<Commande> getCommandes() {
        return commandeService.getCommandes();
    }

    @GetMapping("/aPreparer")
    public List<Commande> getCommandesAPreparer() {
        return commandeService.getCommandesAPreparer();
    }

    @GetMapping("/enPreparation")
    public List<Commande> getCommandesEnPreparation() {
        return commandeService.getCommandesEnPreparation();
    }

    @GetMapping("/pretes")
    public List<Commande> getCommandesPretes() {
        return commandeService.getCommandesPretes();
    }

    // Put commandes

    @PutMapping("/{idCommande}/preparation")
    public ResponseEntity<Void> commencerPreparation(@PathVariable Long idCommande) {
        if (idCommande == null || idCommande <= 0) {
            return ResponseEntity.badRequest().build();
        }
        commandeService.commencerPreparation(idCommande);
        return ResponseEntity.ok().build();
    }


    @PutMapping("/{idCommande}/terminer")
    public ResponseEntity<Void> terminerPreparation(@PathVariable Long idCommande) {
        commandeService.terminerPreparation(idCommande);
        return ResponseEntity.ok().build();
    }
}
