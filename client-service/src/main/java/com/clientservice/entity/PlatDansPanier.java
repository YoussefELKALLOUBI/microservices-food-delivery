package com.clientservice.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

@Entity
public class PlatDansPanier {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long platId;
    private String nom;
    private double prix;
    private int quantite;
    private String restaurant;
    private String destination;

    @ManyToOne
    @JoinColumn(name = "panier_id")
    @JsonIgnore
    private Panier panier;

    public PlatDansPanier() {}

    public PlatDansPanier(Long platId, String nom, double prix, int quantite, String restaurant) {
        this.platId = platId;
        this.nom = nom;
        this.prix = prix;
        this.quantite = quantite;
        this.restaurant = restaurant;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDestination() {
        return destination;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    public Long getId() { return id; }

    public Long getPlatId() { return platId; }
    public void setPlatId(Long platId) { this.platId = platId; }

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public double getPrix() { return prix; }
    public void setPrix(double prix) { this.prix = prix; }

    public int getQuantite() { return quantite; }
    public void setQuantite(int quantite) { this.quantite = quantite; }

    public Panier getPanier() { return panier; }
    public void setPanier(Panier panier) { this.panier = panier; }

    public String getRestaurant() {
        return restaurant;
    }

    public void setRestaurant(String restaurant) {
        this.restaurant = restaurant;
    }

    // ✅ Méthode de clonage sans rattacher le panier
    public PlatDansPanier cloneSansPanier() {
        PlatDansPanier clone = new PlatDansPanier();
        clone.setPlatId(this.platId);
        clone.setNom(this.nom);
        clone.setPrix(this.prix);
        clone.setQuantite(this.quantite);
        clone.setRestaurant(this.restaurant);
        clone.setDestination(this.destination);
        return clone;
    }

    @Override
    public String toString() {
        return "Plat{" +
                "nom='" + nom + '\'' +
                ", prix=" + prix +
                ", quantite=" + quantite +
                '}';
    }
}
