package fr.univ.miage.restaurants.repository;

import fr.univ.miage.restaurants.entity.Commande;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CommandeRepository extends JpaRepository<Commande, Long> {

    // 🔧 Toutes les commandes d’un restaurateur
    List<Commande> findByRestaurant(String restaurant);

    // 🔧 Commandes à préparer pour un restaurateur
    List<Commande> findByRestaurantAndEnPreparationFalseAndEstPreteFalse(String restaurant);

    // 🔧 Commandes en préparation pour un restaurateur
    List<Commande> findByRestaurantAndEnPreparationTrue(String restaurant);

    // 🔧 Commandes prêtes pour un restaurateur
    List<Commande> findByRestaurantAndEstPreteTrue(String restaurant);
}
