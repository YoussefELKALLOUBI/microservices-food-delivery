package com.livraisonservice.controller;

import com.livraisonservice.entity.Livraison;
import com.livraisonservice.service.LivraisonService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/livraisons")
public class LivraisonController {

    private final LivraisonService livraisonService;

    public LivraisonController(LivraisonService livraisonService) {
        this.livraisonService = livraisonService;
    }

    @GetMapping("/pretes")
    public ResponseEntity<List<Livraison>> getCommandesPretes() {
        return new ResponseEntity<>(livraisonService.getCommandesPretes(), HttpStatus.OK);
    }

    @PutMapping("/{livraisonId}/accepter")
    public ResponseEntity<Livraison> accepterLivraison(@PathVariable Long livraisonId, @RequestParam Long livreurId) {
        return new ResponseEntity<>(livraisonService.accepterLivraison(livraisonId, livreurId), HttpStatus.OK);
    }

    @PutMapping("/{livraisonId}/livree")
    public ResponseEntity<Livraison> validerLivraison(@PathVariable Long livraisonId) {
        return new ResponseEntity<>(livraisonService.validerLivraison(livraisonId), HttpStatus.OK);
    }
}
