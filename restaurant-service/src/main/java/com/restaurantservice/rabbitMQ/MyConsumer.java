package com.restaurantservice.rabbitMQ;


import com.restaurantservice.entity.Commande;
import com.restaurantservice.repository.CommandeRepository;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
public class MyConsumer {

    @Autowired
    CommandeRepository commandeRepository;

    // Récéption des commandes du service client
    @RabbitListener(queues = "new_commande_queue")
    public void recevoirCommande(CommandeMessage commandeMessage) {

        System.out.println(
                "(Clients -> Restaurants)\n" +
                        "Nouvelle commande chez le restaurant : " + commandeMessage.getRestaurantName() + "\n" +
                        "La commande avec l'ID : {" + commandeMessage.getId() + "},\n" +
                        "Description : {" + commandeMessage.getDescription() + "},\n" +
                        "Du client : {" + commandeMessage.getEmailClient() + "},\n" +
                        "Adresse : {" + commandeMessage.getAdressePostaleClient() + "},\n" +
                        "est à préparer."
        );

        // Vérifier si une commande avec le même ID existe déjà
        Optional<Commande> existingCommande = commandeRepository.findByIdCommande(commandeMessage.getId());

        if (existingCommande.isPresent()) {
            System.out.println("La commande avec l'ID " + commandeMessage.getId() + " existe déjà dans le système.");
            return; // Ne pas ajouter la commande si elle existe déjà
        }

        Commande commandeToSave = new Commande();
        commandeToSave.setRestaurant(commandeMessage.getRestaurantName());
        commandeToSave.setIdCommande(commandeMessage.getId());
        commandeToSave.setDescription(commandeMessage.getDescription());
        commandeToSave.setEmailClient(commandeMessage.getEmailClient());
        commandeToSave.setAdressePostaleClient(commandeMessage.getAdressePostaleClient());

        // Sauvegarder la commande dans le repository
        commandeRepository.save(commandeToSave);

        System.out.println("Commande avec l'ID " + commandeMessage.getId() + " sauvegardée avec succès.");
    }
}
