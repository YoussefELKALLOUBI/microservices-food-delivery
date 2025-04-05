package fr.univ.miage.restaurants.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Commande {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idCommande;
    private String restaurant;
    private String description;
    private String emailClient;
    private String adressePostaleClient;
    private boolean enPreparation;
    private boolean estPrete;

    public Commande(String description, String emailClient, String adressePostaleClient, String restaurant) {
        this.description = description;
        this.emailClient = emailClient;
        this.adressePostaleClient = adressePostaleClient;
        this.restaurant = restaurant;
        this.enPreparation = false;
        this.estPrete = false;
    }


    public Commande(String description, String emailClient, String adressePostaleClient) {
        this.description = description;
        this.emailClient = emailClient;
        this.adressePostaleClient = adressePostaleClient;
        this.enPreparation = false;
        this.estPrete = false;
    }

    public Commande() {
    }

    public String getDescription() {
        return description;
    }

    public boolean isEnPreparation() {
        return enPreparation;
    }

    public boolean isEstPrete() {
        return estPrete;
    }

    public void setIdCommande(Long idCommande) {
        this.idCommande = idCommande;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setEnPreparation(boolean enPreparation) {
        this.enPreparation = enPreparation;
    }

    public void setEstPrete(boolean estPrete) {
        this.estPrete = estPrete;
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

    public void commencerPreparation() {
        if (!this.estPrete && !this.enPreparation) {
            this.enPreparation = true;
        } else {
            throw new IllegalStateException("La commande est déjà prête.");
        }
    }

    public void terminerPreparation() {
        if (this.enPreparation) {
            this.enPreparation = false;
            this.estPrete = true;
        } else {
            throw new IllegalStateException("Préparer avant de terminer.");
        }
    }

    public Long getIdCommande() {
        return idCommande;
    }

    public String getRestaurant() {
        return restaurant;
    }

    public void setRestaurant(String restaurant) {
        this.restaurant = restaurant;
    }
}
