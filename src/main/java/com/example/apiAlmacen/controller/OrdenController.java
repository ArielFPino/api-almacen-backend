package com.example.apiAlmacen.controller;

import com.example.apiAlmacen.entity.Orden;
import com.example.apiAlmacen.repository.OrdenRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/api/orden")
public class OrdenController {
    @Autowired
    private OrdenRepository ordenRepository;

    @GetMapping
    public List<Orden> listarOrdenes() {
        return ordenRepository.findAll();
    }

    @PostMapping
    public ResponseEntity<Orden> crearOrden(@RequestBody Orden orden) {
        return ResponseEntity.ok(ordenRepository.save(orden));
    }

    // Endpoint especial para actualizar estado (Simulando Webhook de Webpay)
    @PatchMapping("/{id}/pago")
    public ResponseEntity<Orden> actualizarPago(@PathVariable Integer id, @RequestParam String estadoWebpay) {
        Orden orden = ordenRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Orden no encontrada"));

        // CAMBIO AQUÍ: Usamos el nuevo nombre del setter (CamelCase)
        orden.setWebpayStatus(estadoWebpay);

        if(estadoWebpay.equalsIgnoreCase("aprobado")) {
            orden.setEstado("pago_confirmado");
        }
        return ResponseEntity.ok(ordenRepository.save(orden));
    }
}