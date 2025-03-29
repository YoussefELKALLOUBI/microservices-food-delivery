
package com.commandeservice.entity;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
public class Commande {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long clientId;
    private double total;

    @Enumerated(EnumType.STRING)
    private StatutCommande statut;

    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    private List<PlatDansPanier> plats = new ArrayList<>();

    public Commande() {}

    public Commande(Long clientId, List<PlatDansPanier> plats, double total) {
        this.clientId = clientId;
        this.plats = plats;
        this.total = total;
        this.statut = StatutCommande.EN_PREPARATION;
    }

    public Long getId() { return id; }
    public Long getClientId() { return clientId; }
    public List<PlatDansPanier> getPlats() { return plats; }
    public double getTotal() { return total; }
    public StatutCommande getStatut() { return statut; }
    public void setStatut(StatutCommande statut) { this.statut = statut; }
}
