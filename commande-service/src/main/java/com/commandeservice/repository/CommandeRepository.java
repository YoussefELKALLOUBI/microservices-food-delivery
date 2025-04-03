package com.commandeservice.repository;

import com.commandeservice.entity.Commande;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface CommandeRepository extends JpaRepository<Commande, Long> {
    List<Commande> findByClientId(Long clientId);
    Optional<Commande> findById(Long id);
    List<Commande> findByClientUsername(String clientUsername);
}
