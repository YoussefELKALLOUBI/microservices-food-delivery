package com.livraisonservice.event;

import java.io.Serializable;

public class PlatPretEvent implements Serializable {

    private Long commandeId;

    public PlatPretEvent() {}

    public PlatPretEvent(Long commandeId) {
        this.commandeId = commandeId;
    }

    public Long getCommandeId() { return commandeId; }
    public void setCommandeId(Long commandeId) { this.commandeId = commandeId; }
}
