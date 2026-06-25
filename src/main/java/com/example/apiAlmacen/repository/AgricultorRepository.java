package com.example.apiAlmacen.repository;

import com.example.apiAlmacen.entity.Agricultor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AgricultorRepository extends JpaRepository<Agricultor, Integer> {
    Agricultor findByRut(String rut);
}