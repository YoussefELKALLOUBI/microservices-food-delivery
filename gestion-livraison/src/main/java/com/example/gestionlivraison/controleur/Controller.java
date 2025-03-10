package com.example.gestionlivraison.controleur;

import com.example.gestionlivraison.DTO.CommandeDTO;
import com.example.gestionlivraison.DTO.LivreurDTO;
import com.example.gestionlivraison.services.GestionLivraison;

import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
@RestController
@RequestMapping("/livraisons")
public class Controller {
    @Autowired
    private GestionLivraison gestionLivraison;
    @PostMapping("/inscription")
    public String inscrireLivreur(@RequestBody LivreurDTO livreurDTO) {
        return "Livreur inscrit avec succès : " + livreurDTO.getNom();
    }

    @PostMapping("/connexion")
    public String connecterLivreur(@RequestBody LivreurDTO livreurDTO) {
        return "Livreur connecté : " + livreurDTO.getEmail();
    }

    @PostMapping("/attribuer")
    public String attribuerCommande(@RequestBody CommandeDTO commandeDTO) {
        double distance = gestionLivraison.calculerDistance(commandeDTO.getAdresseLivraison());
        double tempsEstime = gestionLivraison.estimerTempsLivraison(distance);
        return "Commande attribuée. Distance: " + distance + " km, Temps estimé: " + tempsEstime + " min";
    }

    @PostMapping("/commencer")
    public String commencerLivraison(@RequestParam int idCommande) {
        return gestionLivraison.traiterLivraison(idCommande);
    }
    @PostMapping("/terminer")
    public String terminerLivraison(@RequestParam int idCommande, @RequestParam Double pourboire) {
        return "Livraison " + idCommande + " terminée avec un pourboire de " + pourboire + "€";
    }
}
