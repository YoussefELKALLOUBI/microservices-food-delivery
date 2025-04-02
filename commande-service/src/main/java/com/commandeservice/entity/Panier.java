package com.commandeservice.entity;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
public class Panier {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String clientUsername; // à la place de clientId

    @OneToMany(mappedBy = "panier", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<PlatDansPanier> plats = new ArrayList<>();

    private double total = 0.0;

    public Panier() {}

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

    public void setTotal(double total) {
        this.total = total;
    }

    public void addPlat(PlatDansPanier plat) {
        plats.add(plat);
        plat.setPanier(this);
        total += plat.getPrix() * plat.getQuantite();
    }
}
