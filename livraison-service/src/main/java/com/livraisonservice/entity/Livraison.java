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
    //private Long livreurId;

    @Enumerated(EnumType.STRING)
    private StatutLivraison statut;

    public Livraison() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getCommandeId() { return commandeId; }
    public void setCommandeId(Long commandeId) { this.commandeId = commandeId; }

    //public Long getLivreurId() { return livreurId; }
    //public void setLivreurId(Long livreurId) { this.livreurId = livreurId; }

    public StatutLivraison getStatut() { return statut; }
    public void setStatut(StatutLivraison statut) { this.statut = statut; }
    public String getLivreurUsername() { return livreurUsername; }
    public void setLivreurUsername(String username) { this.livreurUsername = username; }

}
