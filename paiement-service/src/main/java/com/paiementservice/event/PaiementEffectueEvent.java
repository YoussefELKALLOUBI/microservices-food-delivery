package com.paiementservice.event;

import java.io.Serializable;

public class PaiementEffectueEvent implements Serializable {

    private Long commandeId;
    private Long clientId;

    public PaiementEffectueEvent() {}

    public PaiementEffectueEvent(Long commandeId, Long clientId) {
        this.commandeId = commandeId;
        this.clientId = clientId;
    }

    public Long getCommandeId() { return commandeId; }
    public void setCommandeId(Long commandeId) { this.commandeId = commandeId; }

    public Long getClientId() { return clientId; }
    public void setClientId(Long clientId) { this.clientId = clientId; }
}
