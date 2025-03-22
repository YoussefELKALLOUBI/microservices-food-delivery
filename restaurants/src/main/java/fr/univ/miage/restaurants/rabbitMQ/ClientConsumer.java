package fr.univ.miage.restaurants.rabbitMQ;

import fr.univ.miage.restaurants.entities.Menu;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class ClientConsumer {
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

    // Récupérer les menus créés
    @RabbitListener(queues = "menu_queue")
    public void recevoirMenu(Menu nouveauMenu) {
        System.out.println("(Restaurants -> Clients) : Nouveau menu créé (à enregistrer: " + nouveauMenu + ")");
    }
}