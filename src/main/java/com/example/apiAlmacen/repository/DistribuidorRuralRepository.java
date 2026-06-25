package com.example.apiAlmacen.repository;

import com.example.apiAlmacen.entity.DistribuidorRural;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DistribuidorRuralRepository extends JpaRepository<DistribuidorRural, Integer> {
    // Aquí puedes agregar métodos personalizados, por ejemplo:
    //DistribuidorRural findByEmail(String email);
}