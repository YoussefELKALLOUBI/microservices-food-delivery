package fr.univ.miage.restaurants.dto;

public class CommandeDTO {
    private Long idCommande;
    private String nomMenu;
    private boolean enPreparation;
    private boolean estPrete;

    // Constructeur
    public CommandeDTO(Long idCommande, String nomMenu) {
        this.idCommande = idCommande;
        this.nomMenu = nomMenu;
        this.enPreparation = enPreparation;
        this.estPrete = estPrete;
    }

    // Getters et Setters
    public Long getIdCommande() {
        return idCommande;
    }

    public void commencerPreparation() {
        if (!this.estPrete){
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
}
