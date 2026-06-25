package com.example.apiAlmacen.repository;

import com.example.apiAlmacen.entity.PagoRegistro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface PagoRegistroRepository extends JpaRepository<PagoRegistro, Integer> {
    Optional<PagoRegistro> findByWebpayToken(String webpayToken);
}