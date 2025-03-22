package fr.univ.miage.restaurants.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;

@Entity
public class Menu {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private String id;
    private String nom;
    private String composants;
    private double prix;
    private String restaurant;

    // Constructeur sans argument nécessaire pour JPA
    public Menu() {
    }

    // Constructeur avec arguments pour initialiser l'entité
    public Menu(String nom, String composants, double prix, String restaurant) {
        this.nom = nom;
        this.composants = composants;
        this.prix = prix;
        this.restaurant = restaurant;
    }

    // Getters et Setters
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

    public String getRestaurant() {
        return restaurant;
    }

    public void setRestaurant(String restaurant) {
        this.restaurant = restaurant;
    }
}

