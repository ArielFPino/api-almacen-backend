package com.example.apiAlmacen.controller;

import com.example.apiAlmacen.entity.Inventario;
import com.example.apiAlmacen.repository.InventarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;

@RestController
@RequestMapping("/api/inventario")
@CrossOrigin(origins = "*") // Añadido por si acaso para evitar problemas de CORS desde Django/Frontend
public class InventarioController {

    @Autowired
    private InventarioRepository inventarioRepository;

    @GetMapping
    public List<Inventario> listarTodoElInventario() {
        return inventarioRepository.findAll();
    }

    @GetMapping("/producto/{id}")
    public List<Inventario> buscarPorProducto(@PathVariable int id) {
        return inventarioRepository.buscarPorIdProducto(id);
    }

    // ✅ MÉTODO POST AGREGADO AQUÍ
    @PostMapping
    public ResponseEntity<Inventario> crearInventario(@RequestBody Inventario nuevoInventario) {
        Inventario inventarioGuardado = inventarioRepository.save(nuevoInventario);
        return ResponseEntity.status(HttpStatus.CREATED).body(inventarioGuardado);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Inventario> actualizarStock(@PathVariable Integer id, @RequestBody Inventario nuevoInventario) {
        Inventario existente = inventarioRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Item no encontrado"));

        existente.setCantidadDisponible(nuevoInventario.getCantidadDisponible());
        existente.setUbicacionAlmacen(nuevoInventario.getUbicacionAlmacen());

        return ResponseEntity.ok(inventarioRepository.save(existente));
    }
}