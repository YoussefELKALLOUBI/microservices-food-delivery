package fr.univ.miage.restaurants.repository;

import fr.univ.miage.restaurants.entity.Commande;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CommandeRepository extends JpaRepository<Commande, Long> {
    // Commandes à préparer (ni en préparation ni prêtes)
    List<Commande> findByEnPreparationFalseAndEstPreteFalse();

    // Commandes en cours de préparation
    List<Commande> findByEnPreparationTrue();

    // Commandes prêtes
    List<Commande> findByEstPreteTrue();
}
