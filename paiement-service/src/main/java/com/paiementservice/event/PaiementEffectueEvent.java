package com.paiementservice.event;

import java.io.Serializable;

public class PaiementEffectueEvent implements Serializable {

    private Long commandeId;
    private String clientUsername;
    public PaiementEffectueEvent() {}

    public PaiementEffectueEvent(Long commandeId, String clientUsername) {
        this.commandeId = commandeId;
        this.clientUsername = clientUsername;
    }

    public Long getCommandeId() { return commandeId; }
    public void setCommandeId(Long commandeId) { this.commandeId = commandeId; }



    public String getClientUsername() {
        return clientUsername;
    }

    public void setClientUsername(String clientUsername) {
        this.clientUsername = clientUsername;
    }
}
