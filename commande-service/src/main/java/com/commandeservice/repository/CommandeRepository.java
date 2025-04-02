package com.commandeservice.repository;

import com.commandeservice.entity.Commande;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface CommandeRepository extends JpaRepository<Commande, Long> {
    List<Commande> findByClientUsername(String clientUsername);
}
