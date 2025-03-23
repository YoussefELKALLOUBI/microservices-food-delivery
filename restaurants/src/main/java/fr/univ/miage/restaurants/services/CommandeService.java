package fr.univ.miage.restaurants.services;

import fr.univ.miage.restaurants.entities.Commande;
import fr.univ.miage.restaurants.rabbitMQ.CommandeMessage;
import fr.univ.miage.restaurants.repositories.CommandeRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collectors;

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
        // Vérifie si la table est vide avant d'ajouter des commandes
        if (commandeRepository.count() == 0) {
            commandeRepository.save(new Commande("Menu A", "emailA@example.com", "11 rue de bordeaux, 45500 Orléans"));
            commandeRepository.save(new Commande("Menu B", "emailB@example.com", "2 rue de rennes, 45500 Orléans"));
            commandeRepository.save(new Commande("Menu C", "emailC@example.com", "40 rue de bourges, 45500 Orléans"));
        }
    }

    public List<Commande> getCommandes() {
        return commandeRepository.findAll();
    }

    private List<Commande> filtrerCommandes(Predicate<Commande> condition) {
        return commandeRepository.findAll().stream()
                .filter(condition)
                .collect(Collectors.toList());
    }

    public List<Commande> getNouvellesCommandes() {
        return filtrerCommandes(c -> !c.isEnPreparation() && !c.isEstPrete());
    }

    public List<Commande> getCommandesEnPreparation() {
        return filtrerCommandes(Commande::isEnPreparation);
    }

    public List<Commande> getCommandesPretes() {
        return filtrerCommandes(Commande::isEstPrete);
    }

    @Transactional
    public void commencerPreparation(Long idCommande) {
        Commande commande = commandeRepository.findById(idCommande)
                .orElseThrow(() -> new IllegalArgumentException("Commande non trouvée avec l'ID: " + idCommande));

        commande.commencerPreparation();
        commandeRepository.save(commande);

        // Envoi du message RabbitMQ
        CommandeMessage message = new CommandeMessage(idCommande, commande.getDescription(), "enPreparation", commande.getEmailClient());
        rabbitTemplate.convertAndSend("commande.exchange", "preparation_routing", message);
    }

    @Transactional
    public void terminerPreparation(Long idCommande) {
        Commande commande = commandeRepository.findById(idCommande)
                .orElseThrow(() -> new IllegalArgumentException("Commande non trouvée avec l'ID: " + idCommande));

        commande.terminerPreparation();
        commandeRepository.save(commande);

        // Envoi du message RabbitMQ
        CommandeMessage message = new CommandeMessage(idCommande, commande.getDescription(), "terminee", commande.getEmailClient(), commande.getAdressePostaleClient());
        rabbitTemplate.convertAndSend("commande.exchange", "preparation_routing", message);
        rabbitTemplate.convertAndSend("commande.exchange", "livraison_routing", message);
    }
}
