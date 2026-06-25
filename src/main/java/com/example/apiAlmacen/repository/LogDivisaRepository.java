package com.example.apiAlmacen.repository;

import com.example.apiAlmacen.entity.LogConversionDivisa; // Nombre exacto de tu archivo entity
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface LogDivisaRepository extends JpaRepository<LogConversionDivisa, Integer> {

    // En lugar de email, busquemos por éxito de la consulta (útil para el examen)
    List<LogConversionDivisa> findByExito(boolean exito);
}