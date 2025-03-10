package com.example.gestionlivraison.services;

import com.example.gestionlivraison.modele.Commande;
import com.example.gestionlivraison.modele.Livraison;
import com.example.gestionlivraison.modele.Livreur;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Collection;

@Service
public class GestionLivraison {

    public double calculerDistance(String adresseLivraison) {
        return Math.random() * 10 + 1; // Simulation
    }

    public double estimerTempsLivraison(double distance) {
        return distance * 2; // Simulation (2 min/km)
    }

    public String traiterLivraison(int idCommande) {
        return "Livraison en cours pour la commande: " + idCommande;
    }

}
