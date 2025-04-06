package com.clientservice.rabbitmq;

import com.clientservice.entity.StatutCommande;
import com.clientservice.repository.CommandeRepository;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class CommandeConsumer {

    @Autowired
    CommandeRepository commandeRepository;

    @RabbitListener(queues = "preparation_queue")
    public void recevoirCommande(CommandeMessage commande) {
        // Traite ici le message reçu
        if ("enPreparation".equals(commande.getEtat())) {
            System.out.println("[To: " + commande.getEmailClient() + "] Objet: Préparation commencée - " + commande.getDescription());
        } else if ("terminee".equals(commande.getEtat())) {
            System.out.println("[To: " + commande.getEmailClient() + "] Objet: Préparation terminée - " + commande.getDescription());
        } else {
            System.out.println("(Restaurants -> Clients) : Etat inconnu pour la commande: " + commande.getDescription());
        }
    }


    @RabbitListener(queues = "livraison_commencee_queue")
    public void livraisonCommencee(CommandeMessage commandeMessage) {
        String message = String.format(
                "[To: %s] : Votre commande est en cours de livraison vers %s ; description : \"%s\". Heure d'arrivée estimée : %s.",
                commandeMessage.getEmailClient(),
                commandeMessage.getAdressePostaleClient(),
                commandeMessage.getDescription(),
                commandeMessage.getDateLivraisonEstimee()
        );

        // Par exemple, affichage ou envoi du message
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
        String message = String.format(
                "[To: %s] : Votre commande est arrivée chez vous à %s ; description : \"%s\".",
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


    // Récupérer les menus créés
    @RabbitListener(queues = "menu_queue")
    public void recevoirMenu(String nouveauMenu) {
        System.out.println("(Restaurants -> Clients) : Nouveau menu créé (à enregistrer: " + nouveauMenu + ")");
    }
}


