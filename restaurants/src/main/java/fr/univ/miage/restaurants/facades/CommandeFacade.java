package fr.univ.miage.restaurants.facades;
import fr.univ.miage.restaurants.entities.Commande;
import fr.univ.miage.restaurants.services.CommandeService;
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

    @PutMapping("/{idCommande}/preparation")
    public void commencerPreparation(@PathVariable Long idCommande) {
        commandeService.commencerPreparation(idCommande);
    }

    @PutMapping("/{idCommande}/terminer")
    public void terminerPreparation(@PathVariable Long idCommande) {
        commandeService.terminerPreparation(idCommande);
    }
}
