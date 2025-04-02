package com.commandeservice.service;

import com.commandeservice.entity.Panier;
import com.commandeservice.entity.PlatDansPanier;
import com.commandeservice.repository.PanierRepository;
import org.springframework.stereotype.Service;

@Service
public class PanierService {

    private final PanierRepository panierRepository;

    public PanierService(PanierRepository panierRepository) {
        this.panierRepository = panierRepository;
    }

    // ✅ Créer un panier pour un utilisateur
    public Panier createPanier(String clientUsername) {
        Panier panier = new Panier();
        panier.setClientUsername(clientUsername);
        panier.setTotal(0.0);
        return panierRepository.save(panier);
    }

    // ✅ Ajouter un plat au panier
    public Panier addPlatToPanier(Long panierId, PlatDansPanier plat) {
        Panier panier = getPanier(panierId);

        // Attacher correctement le plat au panier
        plat.setPanier(panier);
        panier.addPlat(plat);

        return panierRepository.save(panier);
    }

    // ✅ Récupérer un panier ou lancer une erreur
    public Panier getPanier(Long panierId) {
        return panierRepository.findById(panierId)
                .orElseThrow(() -> new RuntimeException("❌ Panier introuvable"));
    }

    // ✅ Vérifier qu’un panier est non vide (utile avant validation)
    public boolean estVide(Long panierId) {
        Panier panier = getPanier(panierId);
        return panier.getPlats().isEmpty();
    }
}
