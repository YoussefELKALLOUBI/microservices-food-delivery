package com.commandeservice.service;

import com.commandeservice.entity.Commande;
import com.commandeservice.entity.Panier;
import com.commandeservice.entity.PlatDansPanier;
import com.commandeservice.entity.StatutCommande;
import com.commandeservice.exception.PanierException;
import com.commandeservice.repository.CommandeRepository;
import com.commandeservice.repository.PanierRepository;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

import com.commandeservice.dto.PaiementRequest;
import org.springframework.web.client.RestTemplate;

@Service
public class CommandeService {

    private final CommandeRepository commandeRepository;
    private final PanierRepository panierRepository;
    private final RestTemplate restTemplate;


    public CommandeService(CommandeRepository commandeRepository, PanierRepository panierRepository, RestTemplate restTemplate) {
        this.commandeRepository = commandeRepository;
        this.panierRepository = panierRepository;
        this.restTemplate = restTemplate;
    }

    public Commande validerPanier(Long panierId, String clientUsername, String authHeader) {
        Panier panier = panierRepository.findById(panierId)
                .orElseThrow(() -> new PanierException("❌ Panier introuvable"));

        if (!panier.getClientUsername().equals(clientUsername)) {
            throw new PanierException("❌ Ce panier ne vous appartient pas.");
        }

        if (panier.getPlats().isEmpty()) {
            throw new PanierException("❌ Le panier est vide. Ajoutez des plats avant de valider.");
        }

        // Clonage sécurisé des plats
        List<PlatDansPanier> platsCopies = panier.getPlats().stream()
                .map(PlatDansPanier::cloneSansPanier)
                .collect(Collectors.toList());

        // Création et sauvegarde de la commande
        Commande commande = new Commande(
                clientUsername,
                platsCopies,
                panier.getTotal()
        );
        commande.setStatut(StatutCommande.EN_PREPARATION);
        Commande savedCommande = commandeRepository.save(commande);

        // 🔁 Appel REST sécurisé vers paiement-service
        PaiementRequest paiement = new PaiementRequest(
                savedCommande.getId(),
                savedCommande.getClientUsername(),
                savedCommande.getTotal(),
                "XXXdkdslkdslll32441234",  // ➜ à rendre dynamique plus tard
                "12/25",
                "123"
        );

        String paiementServiceUrl = "http://localhost:8083/paiement"; // adapte si besoin

        try {
            HttpHeaders headers = new HttpHeaders();
            headers.set("Authorization", authHeader); // 🟢 Token JWT du client
            headers.setContentType(MediaType.APPLICATION_JSON);

            HttpEntity<PaiementRequest> request = new HttpEntity<>(paiement, headers);
            restTemplate.postForObject(paiementServiceUrl, request, String.class);
        } catch (Exception e) {
            System.out.println("⚠️ Erreur lors de l'appel au service de paiement : " + e.getMessage());
        }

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
