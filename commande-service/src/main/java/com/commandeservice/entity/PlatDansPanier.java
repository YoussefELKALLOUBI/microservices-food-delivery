
package com.commandeservice.entity;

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

    @ManyToOne
    @JoinColumn(name = "panier_id")
    private Panier panier;

    public PlatDansPanier() {}

    public PlatDansPanier(Long platId, String nom, double prix, int quantite) {
        this.platId = platId;
        this.nom = nom;
        this.prix = prix;
        this.quantite = quantite;
    }

    public Long getId() { return id; }
    public Long getPlatId() { return platId; }
    public String getNom() { return nom; }
    public double getPrix() { return prix; }
    public int getQuantite() { return quantite; }
    public void setPanier(Panier panier) { this.panier = panier; }
}
