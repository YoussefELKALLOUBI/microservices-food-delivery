package com.commandeservice.rabbitmq;

import com.commandeservice.entity.Commande;
import com.commandeservice.entity.StatutCommande;
import com.commandeservice.repository.CommandeRepository;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class CommandeConsumer {

    @Autowired
    CommandeRepository commandeRepository;

    @RabbitListener(queues = "livraison_commencee_queue")
    public void livraisonCommencee(CommandeMessage commandeMessage) {
        String message = String.format("livraison_commencee_queue [%s] Votre commande est en cours de livraison vers %s ; description : \"%s\". Heure d'arrivée estimée: %s.",
                commandeMessage.getEmailClient(),
                commandeMessage.getAdressePostaleClient(),
                commandeMessage.getDescription(),
                commandeMessage.getDateLivraisonEstimee()
        );

        System.out.println(message);

        commandeRepository.findById(commandeMessage.getId())
                .ifPresentOrElse(commande -> {
                    // Commande trouvée, mise à jour du statut
                    commande.setStatut(StatutCommande.EN_LIVRAISON);
                    commandeRepository.save(commande);
                }, () -> {
                    // Commande non trouvée, log de l'erreur sans lancer d'exception
                    System.err.println("ATTENTION: Commande non trouvée avec l'id: " + commandeMessage.getId() +
                            ". Impossible de mettre à jour le statut. Le message sera ignoré.");
                });
    }

    @RabbitListener(queues = "arrivee_queue")
    public void livraisonLivree(CommandeMessage commandeMessage) {
        String message = String.format("arrivee_queue [%s] Votre commande est arrivée chez vous à %s ; description : \"%s\".",
                commandeMessage.getEmailClient(),
                commandeMessage.getAdressePostaleClient(),
                commandeMessage.getDescription()
        );
        System.out.println(message);

        commandeRepository.findById(commandeMessage.getId())
                .ifPresentOrElse(commande -> {
                    // Commande trouvée, mise à jour du statut
                    commande.setStatut(StatutCommande.ARRIVEE);
                    commandeRepository.save(commande);
                }, () -> {
                    // Commande non trouvée, log de l'erreur sans lancer d'exception
                    System.err.println("ATTENTION: Commande non trouvée avec l'id: " + commandeMessage.getId() +
                            ". Impossible de mettre à jour le statut. Le message sera ignoré.");
                });
    }
}


