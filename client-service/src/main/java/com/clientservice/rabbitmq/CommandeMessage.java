package com.clientservice.rabbitmq;

import java.io.Serializable;

public class CommandeMessage implements Serializable {
    private Long id;
    private String description;
    private String etat; // "enEreparation" ou "terminee"
    private String emailClient;
    private String adressePostaleClient;
    private String dateLivraisonEstimee;
    private String restaurantName;

    // Constructeurs
    public CommandeMessage() {}

    public CommandeMessage(Long id, String description, String etat, String emailClient, String adressePostaleClient) {
        this.id = id;
        this.description = description;
        this.etat = etat;
        this.emailClient = emailClient;
        this.adressePostaleClient = adressePostaleClient;
    }

    // Getters et setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getEtat() { return etat; }
    public void setEtat(String etat) { this.etat = etat; }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getEmailClient() {
        return emailClient;
    }

    public void setEmailClient(String emailClient) {
        this.emailClient = emailClient;
    }

    public String getAdressePostaleClient() {
        return adressePostaleClient;
    }

    public void setAdressePostaleClient(String adressePostaleClient) {
        this.adressePostaleClient = adressePostaleClient;
    }

    public String getDateLivraisonEstimee() {
        return dateLivraisonEstimee;
    }

    public void setDateLivraisonEstimee(String dateLivraisonEstimee) {
        this.dateLivraisonEstimee = dateLivraisonEstimee;
    }

    public String getRestaurantName() {
        return restaurantName;
    }

    public void setRestaurantName(String restaurantName) {
        this.restaurantName = restaurantName;
    }

    @Override
    public String toString() {
        return "CommandeMessage{" +
                "id=" + id +
                ", description='" + description + '\'' +
                ", etat='" + etat + '\'' +
                ", emailClient='" + emailClient + '\'' +
                ", adressePostaleClient='" + adressePostaleClient + '\'' +
                '}';
    }
}

