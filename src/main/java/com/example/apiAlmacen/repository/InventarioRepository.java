package com.example.apiAlmacen.repository;

import com.example.apiAlmacen.entity.Inventario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface InventarioRepository extends JpaRepository<Inventario, Integer> {

    /**
     * Ahora usamos la variable idProducto (sin guion bajo)
     * que definimos en la clase Inventario.
     */
    @Query("SELECT i FROM Inventario i WHERE i.idProducto = :id")
    List<Inventario> buscarPorIdProducto(@Param("id") int id);

    /**
     * Bonus: Ahora que quitamos los guiones bajos de la Entity,
     * si quisieras podrías usar este método estándar sin @Query
     * y Spring lo entendería perfectamente:
     */
    // List<Inventario> findByIdProducto(int idProducto);
}