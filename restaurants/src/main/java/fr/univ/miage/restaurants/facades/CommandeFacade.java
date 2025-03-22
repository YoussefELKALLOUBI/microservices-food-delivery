package fr.univ.miage.restaurants.facades;
import fr.univ.miage.restaurants.entities.Commande;
import fr.univ.miage.restaurants.services.CommandeService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/commandes")
public class CommandeFacade {
    private final CommandeService commandeService;

    public CommandeFacade(CommandeService commandeService) {
        this.commandeService = commandeService;
    }

    @GetMapping("/all")
    public List<Commande> getCommandes() {
        return commandeService.getCommandes();
    }

    @GetMapping("/nouvelles")
    public List<Commande> getNouvellesCommandes() {
        return commandeService.getNouvellesCommandes();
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
        commandeService.commencerPreparation(idCommande);
        return ResponseEntity.ok().build();
    }

    @PutMapping("/{idCommande}/terminer")
    public ResponseEntity<Void> terminerPreparation(@PathVariable Long idCommande) {
        commandeService.terminerPreparation(idCommande);
        return ResponseEntity.ok().build();
    }
}
