package com.example.gestionlivraison.DTO;

public class CommandeDTO {
    private int id;
    private String adresseLivraison;
    private String statut;
    private Double distance;
    private Double pourboire;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getAdresseLivraison() {
        return adresseLivraison;
    }

    public void setAdresseLivraison(String adresseLivraison) {
        this.adresseLivraison = adresseLivraison;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    public Double getDistance() {
        return distance;
    }

    public void setDistance(Double distance) {
        this.distance = distance;
    }

    public Double getPourboire() {
        return pourboire;
    }

    public void setPourboire(Double pourboire) {
        this.pourboire = pourboire;
    }
}
