package com.commandeservice.service;

import com.commandeservice.entity.Commande;
import com.commandeservice.entity.Panier;
import com.commandeservice.entity.PlatDansPanier;
import com.commandeservice.entity.StatutCommande;
import com.commandeservice.exception.PanierException;
import com.commandeservice.repository.CommandeRepository;
import com.commandeservice.repository.PanierRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CommandeService {

    private final CommandeRepository commandeRepository;
    private final PanierRepository panierRepository;

    public CommandeService(CommandeRepository commandeRepository, PanierRepository panierRepository) {
        this.commandeRepository = commandeRepository;
        this.panierRepository = panierRepository;
    }

    public Commande validerPanier(Long panierId, String clientUsername) {
        Panier panier = panierRepository.findById(panierId)
                .orElseThrow(() -> new PanierException("❌ Panier introuvable"));

        if (!panier.getClientUsername().equals(clientUsername)) {
            throw new PanierException("❌ Ce panier ne vous appartient pas.");
        }

        if (panier.getPlats().isEmpty()) {
            throw new PanierException("❌ Le panier est vide. Ajoutez des plats avant de valider.");
        }

        // Clonage sécurisé des plats
        List<PlatDansPanier> platsCopies = panier.getPlats().stream()
                .map(PlatDansPanier::cloneSansPanier)
                .collect(Collectors.toList());

        Commande commande = new Commande(
                clientUsername,
                platsCopies,
                panier.getTotal()
        );
        commande.setStatut(StatutCommande.EN_PREPARATION);

        return commandeRepository.save(commande);
    }

    public Commande getCommande(Long commandeId) {
        return commandeRepository.findById(commandeId)
                .orElseThrow(() -> new PanierException("❌ Commande introuvable"));
    }

    public List<Commande> getCommandesByClient(String clientUsername) {
        return commandeRepository.findByClientUsername(clientUsername);
    }
}
