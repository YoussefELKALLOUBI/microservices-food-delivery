package com.livraisonservice.service;

import com.livraisonservice.entity.Livraison;
import com.livraisonservice.entity.StatutLivraison;
import com.livraisonservice.event.CommandeLivreeEvent;
import com.livraisonservice.event.PlatPretEvent;
import com.livraisonservice.rabbitmq.CommandeMessage;
import com.livraisonservice.repository.LivraisonRepository;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LivraisonService {

    private final LivraisonRepository livraisonRepository;
    private final RabbitTemplate rabbitTemplate;

    public LivraisonService(LivraisonRepository livraisonRepository, RabbitTemplate rabbitTemplate) {
        this.livraisonRepository = livraisonRepository;
        this.rabbitTemplate = rabbitTemplate;
    }

    public List<Livraison> getCommandesALivrer() {
        return livraisonRepository.findByStatut(StatutLivraison.ALIVRER);
    }

    public Livraison accepterLivraison(Long commandeId, String livreurUsername) {
        Livraison livraison = livraisonRepository.findByCommandeIdAndStatut(commandeId, StatutLivraison.ALIVRER)
                .orElseThrow(() -> new RuntimeException("Commande non trouvée"));

        // Mettre à jour l'état de la livraison
        livraison.setStatut(StatutLivraison.EN_LIVRAISON);
        livraison.setLivreurUsername(livreurUsername);
        livraison.setDateLivraisonEstimee("15:15");
        Livraison updatedLivraison = livraisonRepository.save(livraison);

        // Envoi du message RabbitMQ
        CommandeMessage commandeALivrer = new CommandeMessage(
                updatedLivraison.getCommandeId(),
                updatedLivraison.getDescriptionCommande(),
                "en_livraison",
                updatedLivraison.getEmailClient(),
                updatedLivraison.getAdressePostaleClient());
        commandeALivrer.setDateLivraisonEstimee("15:15");

        rabbitTemplate.convertAndSend("commande.exchange", "livraison_commencee_routing", commandeALivrer);

        return updatedLivraison;
    }

    public Livraison validerLivraison(Long commandeId, String livreurUsername) {
        Livraison livraison = livraisonRepository.findByCommandeIdAndStatut(commandeId, StatutLivraison.EN_LIVRAISON)
                .orElseThrow(() -> new RuntimeException("Commande non trouvée"));

        if (!livreurUsername.equals(livraison.getLivreurUsername())) {
            throw new RuntimeException("❌ Cette livraison ne vous appartient pas.");
        }

        livraison.setLivreurUsername(livreurUsername);
        livraison.setStatut(StatutLivraison.LIVREE);
        Livraison updatedLivraison = livraisonRepository.save(livraison);

        CommandeMessage commandeArrivee = new CommandeMessage(
                updatedLivraison.getCommandeId(),
                updatedLivraison.getDescriptionCommande(),
                "livree",
                updatedLivraison.getEmailClient(),
                updatedLivraison.getAdressePostaleClient());

        rabbitTemplate.convertAndSend("commande.exchange", "arrivee_routing", commandeArrivee);

        return updatedLivraison;
    }

    public List<Livraison> getLivraisonsPourLivreur(String livreurUsername) {
        return livraisonRepository.findByLivreurUsername(livreurUsername);
    }

    @RabbitListener(queues = "platPretQueue")
    public void recevoirCommandePrete(PlatPretEvent event) {
        Livraison livraison = new Livraison();
        livraison.setCommandeId(event.getCommandeId());
        livraison.setStatut(StatutLivraison.ALIVRER);
        livraisonRepository.save(livraison);
    }
}
