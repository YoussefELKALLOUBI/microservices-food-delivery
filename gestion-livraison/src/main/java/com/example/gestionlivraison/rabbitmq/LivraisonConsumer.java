package com.example.gestionlivraison.rabbitmq;
import com.example.gestionlivraison.services.GestionLivraison;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

@Component
public class LivraisonConsumer {
    @Autowired
    private GestionLivraison gestionLivraison;
    @Autowired
    private RabbitTemplate rabbitTemplate;


    // Recevoir les commandes prêtes à être livrés,
    // avec l'ID commande, la description et l'email client
    @RabbitListener(queues = "livraison_queue")
    public void recevoirMessage(CommandeMessage commandeMessage) {
        System.out.println("(Restaurants -> Livraison) La commande avec l'ID {" + commandeMessage.getId()
                + "} et la description suivante : {" + commandeMessage.getDescription()
                + "} est prête à être livrée au client {" + commandeMessage.getEmailClient()
                + "} à {" + commandeMessage.getAdressePostaleClient()
                + "}"
        );
    }

    public void recevoirMessage(String message) {
        System.out.println("(Livraison) Commande prête à livrer : " + message);

        try {
            String[] data = message.split(","); // Supposons un format "id:123,adresse:xyz"
            int idCommande = (int) Long.parseLong(data[0].split(":")[1]);
            String adresseLivraison = data[1].split(":")[1];
            attribuerCommandeALivreur(idCommande, adresseLivraison);
        } catch (Exception e) {
            System.out.println("(Livraison) Erreur lors du traitement du message : " + e.getMessage());
        }
    }
    private void attribuerCommandeALivreur(int idCommande, String adresseLivraison) {
        System.out.println("(Livraison) Attribution de la commande " + idCommande + " à un livreur.");
        double distance = gestionLivraison.calculerDistance(adresseLivraison);
        double tempsEstime = gestionLivraison.estimerTempsLivraison(distance);
        System.out.println("(Livraison) Commande attribuée. Distance: " + distance + " km, Temps estimé: " + tempsEstime + " min");

        envoyerMessageLivraison(idCommande, "en cours de livraison");
        String statut = gestionLivraison.traiterLivraison(idCommande);
        envoyerMessageLivraison(idCommande, statut);
    }
    public void envoyerMessageLivraison(int idCommande, String statut) {
        System.out.println("(Livraison) Commande " + idCommande + " - Statut : " + statut);
        rabbitTemplate.convertAndSend("livraison_status_queue", "id:" + idCommande + ",statut:" + statut);
    }


}


