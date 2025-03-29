package com.livraisonservice.event;

import java.io.Serializable;

public class CommandeLivreeEvent implements Serializable {

    private Long commandeId;

    public CommandeLivreeEvent() {}

    public CommandeLivreeEvent(Long commandeId) {
        this.commandeId = commandeId;
    }

    public Long getCommandeId() { return commandeId; }
    public void setCommandeId(Long commandeId) { this.commandeId = commandeId; }
}
