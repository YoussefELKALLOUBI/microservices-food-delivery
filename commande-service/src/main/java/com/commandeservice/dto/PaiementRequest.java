package com.commandeservice.dto;

public class PaiementRequest {
    private Long commandeId;
    private String clientUsername;
    private double montant;
    private String numeroCarte;
    private String dateExpiration;
    private String cvc;

    public PaiementRequest() {}

    public PaiementRequest(Long commandeId, String clientUsername, double montant,
                           String numeroCarte, String dateExpiration, String cvc) {
        this.commandeId = commandeId;
        this.clientUsername = clientUsername;
        this.montant = montant;
        this.numeroCarte = numeroCarte;
        this.dateExpiration = dateExpiration;
        this.cvc = cvc;
    }

    public Long getCommandeId() { return commandeId; }
    public void setCommandeId(Long commandeId) { this.commandeId = commandeId; }

    public String getClientUsername() { return clientUsername; }
    public void setClientUsername(String clientUsername) { this.clientUsername = clientUsername; }

    public double getMontant() { return montant; }
    public void setMontant(double montant) { this.montant = montant; }

    public String getNumeroCarte() { return numeroCarte; }
    public void setNumeroCarte(String numeroCarte) { this.numeroCarte = numeroCarte; }

    public String getDateExpiration() { return dateExpiration; }
    public void setDateExpiration(String dateExpiration) { this.dateExpiration = dateExpiration; }

    public String getCvc() { return cvc; }
    public void setCvc(String cvc) { this.cvc = cvc; }
}
