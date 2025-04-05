package com.clientservice.repository;

import com.clientservice.entity.Commande;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface CommandeRepository extends JpaRepository<Commande, Long> {
    Optional<Commande> findById(Long id);
    List<Commande> findByClientUsername(String clientUsername);
}
