package com.livraisonservice.entity;

import jakarta.persistence.*;

@Entity
public class Livraison {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "livreur_username")
    private String livreurUsername;


    private Long commandeId;
    private Long livreurId;

    @Enumerated(EnumType.STRING)
    private StatutLivraison statut;

    private String descriptionCommande;
    private String adressePostaleClient;
    private String emailClient;
    private String dateLivraisonEstimee;

    public Livraison() {}

    public Livraison(Long commandeId, StatutLivraison statut, String descriptionCommande,  String emailClient, String adressePostaleClient) {
        this.commandeId = commandeId;
        this.statut = statut;
        this.descriptionCommande = descriptionCommande;
        this.adressePostaleClient = adressePostaleClient;
        this.emailClient = emailClient;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getCommandeId() { return commandeId; }
    public void setCommandeId(Long commandeId) { this.commandeId = commandeId; }

    public Long getLivreurId() { return livreurId; }
    public void setLivreurId(Long livreurId) { this.livreurId = livreurId; }

    public StatutLivraison getStatut() { return statut; }
    public void setStatut(StatutLivraison statut) { this.statut = statut; }

    public String getDescriptionCommande() {
        return descriptionCommande;
    }

    public void setDescriptionCommande(String descriptionCommande) {
        this.descriptionCommande = descriptionCommande;
    }

    public String getAdressePostaleClient() {
        return adressePostaleClient;
    }

    public void setAdressePostaleClient(String adressePostaleClient) {
        this.adressePostaleClient = adressePostaleClient;
    }

    public String getEmailClient() {
        return emailClient;
    }

    public void setEmailClient(String emailClient) {
        this.emailClient = emailClient;
    }

    public String getDateLivraisonEstimee() {
        return dateLivraisonEstimee;
    }

    public void setDateLivraisonEstimee(String dateLivraisonEstimee) {
        this.dateLivraisonEstimee = dateLivraisonEstimee;
    }
    public String getLivreurUsername() { return livreurUsername; }
    public void setLivreurUsername(String username) { this.livreurUsername = username; }

}
