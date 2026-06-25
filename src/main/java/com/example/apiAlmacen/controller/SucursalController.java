package com.example.apiAlmacen.controller;

import com.example.apiAlmacen.entity.Sucursal;
import com.example.apiAlmacen.repository.SucursalRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/api/sucursal")
public class SucursalController {
    @Autowired
    private SucursalRepository sucursalRepository;

    @GetMapping
    public List<Sucursal> listarSucursales() {
        return sucursalRepository.findAll();
    }

    @PostMapping
    public ResponseEntity<Sucursal> crearSucursal(@RequestBody Sucursal sucursal) {
        return ResponseEntity.ok(sucursalRepository.save(sucursal));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Sucursal> actualizarSucursal(@PathVariable Integer id, @RequestBody Sucursal datos) {
        Sucursal s = sucursalRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Sucursal no encontrada"));
        s.setNombre(datos.getNombre());
        s.setDireccion(datos.getDireccion());
        return ResponseEntity.ok(sucursalRepository.save(s));
    }
}