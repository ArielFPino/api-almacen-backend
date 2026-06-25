package com.example.apiAlmacen.repository;

import com.example.apiAlmacen.entity.Sucursal;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SucursalRepository extends JpaRepository<Sucursal, Integer> {
    // Aquí puedes agregar métodos personalizados, por ejemplo:
    Sucursal findByEmail(String email);
}