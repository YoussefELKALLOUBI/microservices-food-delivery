package fr.univ.miage.restaurants.entities;

import java.util.HashMap;
import java.util.Map;
public class CommandeInClient {

    private Map<String, Integer> menus;

    public CommandeInClient() {
        menus = new HashMap<>();
    }

    // Méthode pour ajouter un menu avec sa quantité
    public void ajouterMenu(String nomMenu, int quantite) {
        if (menus.containsKey(nomMenu)) {
            // Si le menu est déjà dans la commande, on incrémente la quantité
            menus.put(nomMenu, menus.get(nomMenu) + quantite);
        } else {
            // Sinon, on l'ajoute à la commande
            menus.put(nomMenu, quantite);
        }
    }

    // Méthode pour afficher les détails de la commande
    public void afficherCommande() {
        System.out.println("Détails de la commande : ");
        for (Map.Entry<String, Integer> entry : menus.entrySet()) {
            System.out.println("Menu : " + entry.getKey() + " | Quantité : " + entry.getValue());
        }
    }

    public static void main(String[] args) {
        CommandeInClient commande = new CommandeInClient();
        commande.ajouterMenu("Burger", 2);
        commande.ajouterMenu("Frites", 1);
        commande.ajouterMenu("Salade", 3);

        // Afficher la commande
        commande.afficherCommande();
    }


}
