package fr.univ.miage.restaurants.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Commande {

    @Id
    private Long idCommande;
    private String description;
    private String emailClient;
    private boolean enPreparation;
    private boolean estPrete;

    public Commande(String description, String emailClient) {
        this.description = description;
        this.emailClient = emailClient;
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
}
