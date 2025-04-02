package com.commandeservice.service;

import com.commandeservice.dto.PaiementRequest;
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
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CommandeService {

    private final CommandeRepository commandeRepository;
    private final PanierRepository panierRepository;
    private final RestTemplate restTemplate = new RestTemplate();

    public CommandeService(CommandeRepository commandeRepository, PanierRepository panierRepository) {
        this.commandeRepository = commandeRepository;
        this.panierRepository = panierRepository;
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

        String paiementServiceUrl = "http://localhost:8083/paiement";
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

        return commandeRepository.save(commande);
    }

    public Commande getCommande(Long commandeId) {
        return commandeRepository.findById(commandeId)
                .orElseThrow(() -> new PanierException("❌ Commande introuvable"));
    }

    public List<Commande> getCommandesByClient(String clientUsername) {
        return commandeRepository.findByClientUsername(clientUsername);
    }
}
