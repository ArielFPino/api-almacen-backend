package com.example.apiAlmacen.repository;

import com.example.apiAlmacen.entity.Orden;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface OrdenRepository extends JpaRepository<Orden, Integer> {
    // Debe ser así:
    Optional<Orden> findByWebpayToken(String webpayToken);
}