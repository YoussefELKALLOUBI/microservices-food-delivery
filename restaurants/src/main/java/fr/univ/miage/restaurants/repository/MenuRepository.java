package fr.univ.miage.restaurants.repository;

import fr.univ.miage.restaurants.entity.Menu;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MenuRepository extends JpaRepository<Menu, Long> {
    List<Menu> findByRestaurant(String restaurant);
    boolean existsByNomAndRestaurant(String nom, String restaurant);
}
