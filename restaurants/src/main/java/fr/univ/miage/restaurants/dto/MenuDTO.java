package fr.univ.miage.restaurants.dto;

import java.util.List;

public class MenuDTO {
    public String nom;
    public String composants;
    public double prix;

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getComposants() {
        return composants;
    }

    public void setComposants(String composants) {
        this.composants = composants;
    }

    public double getPrix() {
        return prix;
    }

    public void setPrix(double prix) {
        this.prix = prix;
    }
}
