package fr.univ.miage.restaurants.rabbitMQ;

import java.io.Serializable;

public class CommandeMessage implements Serializable {
    private Long id;
    private String etat; // "enEreparation" ou "terminee"

    // Constructeurs
    public CommandeMessage() {}

    public CommandeMessage(Long id, String etat) {
        this.id = id;
        this.etat = etat;
    }

    // Getters et setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getEtat() { return etat; }
    public void setEtat(String etat) { this.etat = etat; }

    @Override
    public String toString() {
        return "Commande{id=" + id + ", etat='" + etat + "'}";
    }
}

