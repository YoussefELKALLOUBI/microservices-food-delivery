package com.paiementservice.event;

import java.io.Serializable;

public class PaiementEchoueEvent implements Serializable {

    private Long commandeId;

    public PaiementEchoueEvent() {}

    public PaiementEchoueEvent(Long commandeId) {
        this.commandeId = commandeId;
    }

    public Long getCommandeId() { return commandeId; }
    public void setCommandeId(Long commandeId) { this.commandeId = commandeId; }
}
