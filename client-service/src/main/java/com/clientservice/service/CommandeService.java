package com.clientservice.service;

import com.clientservice.dto.PaiementRequest;
import com.clientservice.entity.Commande;
import com.clientservice.entity.Panier;
import com.clientservice.entity.PlatDansPanier;
import com.clientservice.entity.StatutCommande;
import com.clientservice.exception.PanierException;
import com.clientservice.rabbitmq.CommandeMessage;
import com.clientservice.repository.CommandeRepository;
import com.clientservice.repository.PanierRepository;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CommandeService {

    private final CommandeRepository commandeRepository;
    private final PanierRepository panierRepository;
    private final RestTemplate restTemplate;
    private final RabbitTemplate rabbitTemplate;


    public CommandeService(CommandeRepository commandeRepository, PanierRepository panierRepository, RestTemplate restTemplate, RabbitTemplate rabbitTemplate) {
        this.commandeRepository = commandeRepository;
        this.panierRepository = panierRepository;
        this.restTemplate = restTemplate;
        this.rabbitTemplate = rabbitTemplate;
    }

    public Commande validerPanier(
            Long panierId,
            String clientUsername,
            String authHeader,
            String numeroCarte,
            String dateExpiration,
            String cvc
    ) {
        Panier panier = panierRepository.findById(panierId)
                .orElseThrow(() -> new PanierException("❌ Panier introuvable"));

        if (!panier.getClientUsername().equals(clientUsername)) {
            throw new PanierException("❌ Ce panier ne vous appartient pas.");
        }

        if (panier.getPlats().isEmpty()) {
            throw new PanierException("❌ Le panier est vide. Ajoutez des plats avant de valider.");
        }

        PaiementRequest paiement = new PaiementRequest(
                null,
                clientUsername,
                panier.getTotal(),
                numeroCarte,
                dateExpiration,
                cvc
        );

        String paiementServiceUrl = "http://localhost:8084/paiement";
        String resultatPaiement;

        try {
            HttpHeaders headers = new HttpHeaders();
            headers.set("Authorization", authHeader);
            headers.setContentType(MediaType.APPLICATION_JSON);

            HttpEntity<PaiementRequest> request = new HttpEntity<>(paiement, headers);
            resultatPaiement = restTemplate.postForObject(paiementServiceUrl, request, String.class);

            if (resultatPaiement != null && resultatPaiement.contains("❌")) {
                throw new PanierException("❌ Paiement refusé. Commande annulée.");
            }

        } catch (Exception e) {
            throw new PanierException("❌ Erreur lors de l’appel au service de paiement.");
        }

        List<PlatDansPanier> platsCopies = panier.getPlats().stream()
                .map(PlatDansPanier::cloneSansPanier)
                .collect(Collectors.toList());

        Commande commande = new Commande(clientUsername, platsCopies, panier.getTotal());
        commande.setStatut(StatutCommande.EN_PREPARATION);
        commande.setRestaurant(panier.getPlats().get(0).getRestaurant());
        commande.setDestination(panier.getPlats().get(0).getDestination());


        Commande savedCommande = commandeRepository.save(commande);

        // Rabbit mq
        CommandeMessage commandeMessage = new CommandeMessage();

        commandeMessage.setRestaurantName(savedCommande.getRestaurant());
        commandeMessage.setId(savedCommande.getId());
        commandeMessage.setAdressePostaleClient(savedCommande.getDestination());
        commandeMessage.setDescription(savedCommande.getPlats().toString());
        commandeMessage.setEmailClient(savedCommande.getClientUsername());

        rabbitTemplate.convertAndSend("client.exchange", "new_commande_routing", commandeMessage);

        return savedCommande;
    }

    public Commande getCommande(Long commandeId) {
        return commandeRepository.findById(commandeId)
                .orElseThrow(() -> new PanierException("❌ Commande introuvable"));
    }

    public List<Commande> getCommandesByClient(String clientUsername) {
        return commandeRepository.findByClientUsername(clientUsername);
    }
}
