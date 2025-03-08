package fr.univ.miage.restaurants.entities;

import java.util.List;
import java.util.UUID;

public class Menu {

    private String id;
    private String nom;
    private List<String> composants;
    private double prix;

    public Menu(String nom, List<String> composants, double prix) {
        this.id = UUID.randomUUID().toString();
        this.nom = nom;
        this.composants = composants;
        this.prix = prix;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public List<String> getComposants() {
        return composants;
    }

    public void setComposants(List<String> composants) {
        this.composants = composants;
    }

    public double getPrix() {
        return prix;
    }

    public void setPrix(double prix) {
        this.prix = prix;
    }
}

