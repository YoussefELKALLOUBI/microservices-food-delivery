package com.commandeservice.service;

import com.commandeservice.entity.*;
import com.commandeservice.event.CommandeACuireEvent;
import com.commandeservice.repository.CommandeRepository;
import com.commandeservice.repository.PanierRepository;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CommandeService {

    private final CommandeRepository commandeRepository;
    private final PanierRepository panierRepository;
    private final RabbitTemplate rabbitTemplate;

    public CommandeService(CommandeRepository commandeRepository,
                           PanierRepository panierRepository,
                           RabbitTemplate rabbitTemplate) {
        this.commandeRepository = commandeRepository;
        this.panierRepository = panierRepository;
        this.rabbitTemplate = rabbitTemplate;
    }

    public Commande validerPanier(Long panierId) {
        Panier panier = panierRepository.findById(panierId)
                .orElseThrow(() -> new RuntimeException("Panier non trouvé !"));

        List<PlatDansPanier> platsPourCommande = panier.getPlats().stream()
                .map(plat -> new PlatDansPanier(
                        plat.getPlatId(),
                        plat.getNom(),
                        plat.getPrix(),
                        plat.getQuantite()
                )).toList();

        Commande commande = new Commande(
                panier.getClientId(),
                platsPourCommande,
                panier.getTotal()
        );

        commande = commandeRepository.save(commande);

        // ✅ Créer l'événement à envoyer
        CommandeACuireEvent event = new CommandeACuireEvent(
                commande.getId(),
                commande.getClientId(),
                commande.getPlats().stream().map(PlatDansPanier::getPlatId).toList()
        );

        // ✅ Envoyer l'événement vers RabbitMQ
        rabbitTemplate.convertAndSend("restaurantExchange", "commandeACuireRoutingKey", event);

        // ✅ Supprimer le panier validé
        panierRepository.deleteById(panierId);

        return commande;
    }

    public Commande getCommande(Long commandeId) {
        return commandeRepository.findById(commandeId)
                .orElseThrow(() -> new RuntimeException("Commande non trouvée !"));
    }

    public List<Commande> getCommandesByClient(Long clientId) {
        return commandeRepository.findByClientId(clientId);
    }
}
