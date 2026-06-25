package com.example.apiAlmacen.repository;

import com.example.apiAlmacen.entity.DetalleOrden;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DetalleOrdenRepository extends JpaRepository<DetalleOrden, Integer> {
    // ELIMINA ESTA LÍNEA O COMÉNTALA:
    // Optional<DetalleOrden> findByEmail(String email);
}
