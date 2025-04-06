package com.clientservice.entity;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
public class Commande {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String clientUsername; // Sécurité via token JWT

    private double total;

    private String restaurant;
    private String destination;
    @Enumerated(EnumType.STRING)
    private StatutCommande statut;

    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    private List<PlatDansPanier> plats = new ArrayList<>();

    public Commande() {}

    public Commande(String clientUsername, List<PlatDansPanier> plats, double total) {
        this.clientUsername = clientUsername;
        this.plats = plats;
        this.total = total;
        this.statut = StatutCommande.EN_PREPARATION;
    }

    public String getDestination() {
        return destination;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    public String getRestaurant() {
        return restaurant;
    }

    public void setRestaurant(String restaurant) {
        this.restaurant = restaurant;
    }

    public Long getId() {
        return id;
    }

    public String getClientUsername() {
        return clientUsername;
    }

    public void setClientUsername(String clientUsername) {
        this.clientUsername = clientUsername;
    }

    public List<PlatDansPanier> getPlats() {
        return plats;
    }

    public double getTotal() {
        return total;
    }

    public StatutCommande getStatut() {
        return statut;
    }

    public void setStatut(StatutCommande statut) {
        this.statut = statut;
    }
}
