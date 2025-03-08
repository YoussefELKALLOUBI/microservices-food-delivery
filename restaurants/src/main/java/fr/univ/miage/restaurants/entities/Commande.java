package fr.univ.miage.restaurants.entities;

public class Commande {
    private Long idCommande;
    private String nomMenu;
    private boolean enPreparation;
    private boolean estPrete;

    public String getNomMenu() {
        return nomMenu;
    }

    public boolean isEnPreparation() {
        return enPreparation;
    }

    public boolean isEstPrete() {
        return estPrete;
    }

    public Commande(Long idCommande, String nomMenu) {
        this.idCommande = idCommande;
        this.nomMenu = nomMenu;
        this.enPreparation = false;
        this.estPrete = false;
    }

    public void commencerPreparation() {
        if (!this.estPrete && !this.enPreparation){
            this.enPreparation = true;
        } else {
            throw new IllegalStateException("La commande est déjà prête.");
        }
    }

    public void terminerPreparation() {
        if (this.enPreparation){
            this.enPreparation = false;
            this.estPrete = true;
        } else {
            throw new IllegalStateException("Préparer avant de terminer.");
        }
    }

    public Long getIdCommande() {
        return idCommande;
    }
}
