package com.livraisonservice.repository;

import com.livraisonservice.entity.Livraison;
import com.livraisonservice.entity.StatutLivraison;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

import java.util.List;

@Repository
public interface LivraisonRepository extends JpaRepository<Livraison, Long> {
    List<Livraison> findByStatut(StatutLivraison statut);

    Optional<Livraison> findByCommandeId(Long commandeId);
    Optional<Livraison> findByCommandeIdAndStatut(Long commandeId, StatutLivraison statut);

    List<Livraison> findByStatut(String statut);
    List<Livraison> findByLivreurUsername(String username);

}
