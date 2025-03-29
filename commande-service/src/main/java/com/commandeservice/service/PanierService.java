
package com.commandeservice.service;

import com.commandeservice.entity.Panier;
import com.commandeservice.entity.PlatDansPanier;
import com.commandeservice.repository.PanierRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class PanierService {

    private final PanierRepository panierRepository;

    public PanierService(PanierRepository panierRepository) {
        this.panierRepository = panierRepository;
    }

    public Panier createPanier(Long clientId) {
        Panier panier = new Panier(clientId);
        return panierRepository.save(panier);
    }

    public Panier addPlatToPanier(Long panierId, PlatDansPanier plat) {
        Optional<Panier> panierOptional = panierRepository.findById(panierId);
        if (panierOptional.isEmpty()) {
            throw new RuntimeException("Panier non trouvé !");
        }

        Panier panier = panierOptional.get();
        panier.addPlat(plat);
        return panierRepository.save(panier);
    }

    public Panier getPanier(Long panierId) {
        return panierRepository.findById(panierId)
                .orElseThrow(() -> new RuntimeException("Panier non trouvé !"));
    }
}
