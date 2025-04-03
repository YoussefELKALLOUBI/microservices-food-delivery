package com.livraisonservice.rabbitmq;

import com.livraisonservice.entity.Livraison;
import com.livraisonservice.entity.StatutLivraison;
import com.livraisonservice.repository.LivraisonRepository;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class LivraisonConsumer {

    @Autowired
    private LivraisonRepository livraisonRepository;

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

        Livraison livraison = new Livraison(
                commandeMessage.getId(),
                StatutLivraison.ALIVRER,
                commandeMessage.getDescription(),
                commandeMessage.getEmailClient(),
                commandeMessage.getAdressePostaleClient());

        livraisonRepository.save(livraison);
    }
}


