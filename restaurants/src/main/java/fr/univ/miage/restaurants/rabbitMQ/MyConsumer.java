package fr.univ.miage.restaurants.rabbitMQ;


import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

@Service
public class MyConsumer {

    // Récéption des commandes du service client
    @RabbitListener(queues = "new_commande_queue")
    public void recevoirCommande(Long idCommande, String description, String emailClient) {
        System.out.println("(Clients -> Restaurants) La commande avec l'ID {" + idCommande
                + "} et la description suivante : {" + description
                + "} du client : {" + emailClient
                + "} est à préparer.");
    }
}
