package fr.univ.miage.restaurants.rabbitMQ;

// A mettre dans le micro service client
/*
spring:
  rabbitmq:
    host: localhost        # Hôte RabbitMQ (même hôte ou une autre adresse selon l'architecture)
    port: 5672            # Port RabbitMQ
    username: guest        # Utilisateur
    password: guest        # Mot de passe

docker run -d --name rabbitmq -p 5672:5672 -p 15672:15672 rabbitmq:management

 */


import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class CommandeConsumer {

    @RabbitListener(queues = "preparation_queue")
    public void recevoirCommande(CommandeMessage commande) {
        // Traite ici le message reçu
        if ("enPreparation".equals(commande.getEtat())) {
            System.out.println("(Preparation) En préparation : " + commande);
        } else if ("terminee".equals(commande.getEtat())) {
            System.out.println("(Preparation) Préparation terminée : " + commande);
        } else {
            System.out.println("Message inconnu pour la commande : " + commande);
        }
    }
}

