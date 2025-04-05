package fr.univ.miage.restaurants.service;

import fr.univ.miage.restaurants.entity.Commande;
import fr.univ.miage.restaurants.rabbitMQ.CommandeMessage;
import fr.univ.miage.restaurants.repository.CommandeRepository;
import fr.univ.miage.restaurants.security.SecurityUtils;
import jakarta.annotation.PostConstruct;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CommandeService {

    private final CommandeRepository commandeRepository;
    private final RabbitTemplate rabbitTemplate;

    public CommandeService(CommandeRepository commandeRepository, RabbitTemplate rabbitTemplate) {
        this.commandeRepository = commandeRepository;
        this.rabbitTemplate = rabbitTemplate;
    }

    @PostConstruct
    public void init() {

            commandeRepository.save(new Commande("Menu A", "emailA@example.com", "11 rue de Bordeaux", "restaurateur1"));
            commandeRepository.save(new Commande("Menu B", "emailB@example.com", "12 rue de Paris", "restaurateur1"));
            commandeRepository.save(new Commande("Menu C", "emailC@example.com", "13 rue de Lyon", "restaurateur2"));
        }



    public List<Commande> getCommandes(String restaurant) {
        return commandeRepository.findByRestaurant(restaurant);
    }

    public List<Commande> getCommandesAPreparer(String restaurant) {
        return commandeRepository.findByRestaurantAndEnPreparationFalseAndEstPreteFalse(restaurant);
    }

    public List<Commande> getCommandesEnPreparation(String restaurant) {
        return commandeRepository.findByRestaurantAndEnPreparationTrue(restaurant);
    }

    public List<Commande> getCommandesPretes(String restaurant) {
        return commandeRepository.findByRestaurantAndEstPreteTrue(restaurant);
    }

    @Transactional
    public void commencerPreparation(Long idCommande) {
        String username = SecurityUtils.getCurrentUsername();
        Commande commande = commandeRepository.findById(idCommande)
                .orElseThrow(() -> new IllegalArgumentException("Commande non trouvée"));

        if (!commande.getRestaurant().equals(username)) {
            throw new AccessDeniedException("Cette commande ne vous appartient pas.");
        }

        commande.commencerPreparation();
        commandeRepository.save(commande);

        CommandeMessage commandeMsg = new CommandeMessage(idCommande, commande.getDescription(), "enPreparation", commande.getEmailClient());
        rabbitTemplate.convertAndSend("commande.exchange", "preparation_routing", commandeMsg);
    }

    @Transactional
    public void terminerPreparation(Long idCommande) {
        String username = SecurityUtils.getCurrentUsername();
        Commande commande = commandeRepository.findById(idCommande)
                .orElseThrow(() -> new IllegalArgumentException("Commande non trouvée"));

        if (!commande.getRestaurant().equals(username)) {
            throw new AccessDeniedException("Cette commande ne vous appartient pas.");
        }

        commande.terminerPreparation();
        commandeRepository.save(commande);

        CommandeMessage commandeMsg = new CommandeMessage(idCommande, commande.getDescription(), "terminee", commande.getEmailClient(), commande.getAdressePostaleClient());
        rabbitTemplate.convertAndSend("commande.exchange", "preparation_routing", commandeMsg);
        rabbitTemplate.convertAndSend("commande.exchange", "livraison_routing", commandeMsg);
    }
}
