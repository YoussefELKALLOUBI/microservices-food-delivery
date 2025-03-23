package fr.univ.miage.restaurants.rabbitMQ;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

@Service
public class LivraisonConsumer {

//    @RabbitListener(queues = "livraison_queue")
//    public void recevoirMessage(CommandeMessage commandeMessage) {
//        System.out.println("(Restaurants -> Livraison) La commande avec l'ID {" + commandeMessage.getId()
//                + "} et la description suivante : {" + commandeMessage.getDescription()
//                + "} est prête à être livrée.");
//    }
}