package com.clientservice.repository;

import com.clientservice.entity.Panier;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface PanierRepository extends JpaRepository<Panier, Long> {
    Optional<Panier> findByClientUsername(String clientUsername);
}
