package com.example.apiAlmacen.repository;

import com.example.apiAlmacen.entity.Inventario;
import com.example.apiAlmacen.entity.Producto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface InventarioRepository extends JpaRepository<Inventario, Integer> {

    /**
     * 🔥 SOLUCIÓN DEFINITIVA PARA INACTIVOS SIN STOCK:
     * Al usar 'RIGHT JOIN FETCH i.producto', Hibernate prioriza la tabla Producto.
     * Trae el universo completo del catálogo, tengan o no un registro en la tabla Inventario.
     */
    @Override
    @Query("SELECT i FROM Inventario i RIGHT JOIN FETCH i.producto")
    List<Inventario> findAll();

    /**
     * 🌟 METODO CLAVE PARA LA EDICIÓN:
     * Busca el registro de inventario pasándole el objeto Producto completo.
     */
    Optional<Inventario> findByProducto(Producto producto);

    /**
     * 🌟 QUERY CORREGIDA:
     * Corregido 'p.idProducto' por la ruta válida 'i.producto.idProducto'.
     * Mantenemos el RIGHT JOIN FETCH para asegurar consistencia si se busca un
     * producto inactivo que no tiene stock físico inicializado.
     */
    @Query("SELECT i FROM Inventario i RIGHT JOIN FETCH i.producto WHERE i.producto.idProducto = :id")
    List<Inventario> buscarPorIdProducto(@Param("id") int id);

    /**
     * Usando Query Methods de Spring Data JPA:
     */
    List<Inventario> findByProductoIdProducto(int idProducto);
}