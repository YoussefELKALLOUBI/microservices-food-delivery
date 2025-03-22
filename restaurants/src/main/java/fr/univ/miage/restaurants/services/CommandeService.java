package fr.univ.miage.restaurants.services;

import fr.univ.miage.restaurants.entities.Commande;
import fr.univ.miage.restaurants.rabbitMQ.CommandeMessage;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class CommandeService {

    private final RabbitTemplate rabbitTemplate;

    public CommandeService(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    private List<Commande> commandes = new ArrayList<>() {{
        add(new Commande(1L, "Menu A", "emailA@example.com"));
        add(new Commande(2L, "Menu B", "emailB@example.com"));
        add(new Commande(3L, "Menu C", "emailC@example.com"));
    }};

    public List<Commande> getCommandes() {
        return commandes;
    }



    public List<Commande> getNouvellesCommandes() {
        return commandes.stream()
                .filter(c -> !c.isEnPreparation() && !c.isEstPrete())
                .collect(Collectors.toList());
    }
    public List<Commande> getCommandesEnPreparation() {
        return commandes.stream()
                .filter(c -> c.isEnPreparation())
                .collect(Collectors.toList());
    }

    public List<Commande> getCommandesPretes() {
        return commandes.stream()
                .filter(c -> c.isEstPrete())
                .collect(Collectors.toList());
    }

    public void commencerPreparation(Long idCommande) {
        Commande commande = commandes.stream()
                .filter(c -> c.getIdCommande().equals(idCommande))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Commande non trouvée avec l'ID: " + idCommande));

        commande.commencerPreparation();

        //-------RabbitMQ-------
        CommandeMessage commandePreparationCommencee = new CommandeMessage(idCommande, commande.getDescription(), "enPreparation", commande.getEmailClient());

        // A envoyer au service client
        rabbitTemplate.convertAndSend("commande.exchange", "preparation_routing", commandePreparationCommencee);
        //----------------------
    }


    public void terminerPreparation(Long idCommande) {
        Commande commande = commandes.stream()
                .filter(c -> c.getIdCommande().equals(idCommande))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Commande non trouvée avec l'ID: " + idCommande));

        commande.terminerPreparation();
        //-------RabbitMQ-------
        CommandeMessage commandePreparationTerminee = new CommandeMessage(idCommande, commande.getDescription(), "terminee", commande.getEmailClient());

        // A envoyer au service client
        rabbitTemplate.convertAndSend("commande.exchange", "preparation_routing", commandePreparationTerminee);

        // A envoyer au service livraison
        rabbitTemplate.convertAndSend("commande.exchange", "livraison_routing", commandePreparationTerminee);
        //----------------------
    }
}
