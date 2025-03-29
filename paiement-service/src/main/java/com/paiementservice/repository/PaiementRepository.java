package com.paiementservice.repository;

import com.paiementservice.entity.Paiement;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PaiementRepository extends JpaRepository<Paiement, Long> {
    // Tu peux ajouter des méthodes custom ici si besoin
}
