package fr.univ.miage.restaurants.rabbitMQ;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

@Service
public class LivraisonConsumer {

    @RabbitListener(queues = "livraison_queue")
    public void recevoirMessage(String message) {
        System.out.println("(Livraison) Commande prête à livrer : " + message);
    }
}

