package com.commandeservice.event;

import java.io.Serializable;
import java.util.List;

public class CommandeACuireEvent implements Serializable {

    private Long commandeId;
    private Long clientId;
    private List<Long> platsId;

    public CommandeACuireEvent() {}

    public CommandeACuireEvent(Long commandeId, Long clientId, List<Long> platsId) {
        this.commandeId = commandeId;
        this.clientId = clientId;
        this.platsId = platsId;
    }

    public Long getCommandeId() {
        return commandeId;
    }

    public void setCommandeId(Long commandeId) {
        this.commandeId = commandeId;
    }

    public Long getClientId() {
        return clientId;
    }

    public void setClientId(Long clientId) {
        this.clientId = clientId;
    }

    public List<Long> getPlatsId() {
        return platsId;
    }

    public void setPlatsId(List<Long> platsId) {
        this.platsId = platsId;
    }
}
