package fr.univ.miage.restaurants.rabbitMQ;

import java.io.Serializable;

public class CommandeMessage implements Serializable {
    private Long id;
    private String description;
    private String etat; // "enEreparation" ou "terminee"
    private String emailClient;

    // Constructeurs
    public CommandeMessage() {}

    public CommandeMessage(Long id, String description, String etat, String emailClient) {
        this.id = id;
        this.description = description;
        this.etat = etat;
        this.emailClient = emailClient;
    }

    // Getters et setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getEtat() { return etat; }
    public void setEtat(String etat) { this.etat = etat; }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getEmailClient() {
        return emailClient;
    }

    public void setEmailClient(String emailClient) {
        this.emailClient = emailClient;
    }

    @Override
    public String toString() {
        return "CommandeMessage{" +
                "id=" + id +
                ", description='" + description + '\'' +
                ", etat='" + etat + '\'' +
                ", emailClient='" + emailClient + '\'' +
                '}';
    }
}

