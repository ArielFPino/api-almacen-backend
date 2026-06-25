package com.example.apiAlmacen.controller;

import com.example.apiAlmacen.entity.Producto;
import com.example.apiAlmacen.repository.ProductoRepository;
import com.example.apiAlmacen.service.TipoCambioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/productos")
@CrossOrigin(origins = "*")
public class ProductoController {

    @Autowired
    private ProductoRepository productoRepository;

    @Autowired
    private TipoCambioService tipoCambioService;

    @GetMapping
    public List<Producto> listarProductos() {
        return productoRepository.findAll();
    }

    // --- NUEVO ENDPOINT CORREGIDO PARA EVITAR EL CONFLICTO CON EL ID ---
    @GetMapping("/cotizacion/dolar")
    public Double obtenerDolarActual() {
        return tipoCambioService.obtenerValorDolarActual();
    }

    @GetMapping("/{id}")
    public Producto obtenerProductoPorId(@PathVariable Integer id) {
        return productoRepository.findById(id).orElse(null);
    }

    @PostMapping
    public Producto guardarProducto(@RequestBody Producto producto) {
        Double valorDolarActual = tipoCambioService.obtenerValorDolarActual();

        if (producto.getPrecioBaseUsd() != null) {
            producto.setPrecioClpCache(producto.getPrecioBaseUsd() * valorDolarActual);
            producto.setTipoCambioUsado(valorDolarActual);
        }

        return productoRepository.save(producto);
    }

    @PutMapping("/{id}")
    public Producto actualizarProducto(@PathVariable Integer id, @RequestBody Producto productoDetalles) {
        return productoRepository.findById(id)
                .map(productoExistente -> {
                    productoExistente.setCodigoProducto(productoDetalles.getCodigoProducto());
                    productoExistente.setNombre(productoDetalles.getNombre());
                    productoExistente.setCategoria(productoDetalles.getCategoria());
                    productoExistente.setDescripcion(productoDetalles.getDescripcion());
                    productoExistente.setPrecioBaseUsd(productoDetalles.getPrecioBaseUsd());

                    // --- ACTUALIZACIÓN DINÁMICA DE MONEDA ---
                    if (productoDetalles.getPrecioBaseUsd() != null) {
                        Double valorDolarActual = tipoCambioService.obtenerValorDolarActual();
                        productoExistente.setPrecioClpCache(productoDetalles.getPrecioBaseUsd() * valorDolarActual);
                        productoExistente.setTipoCambioUsado(valorDolarActual);
                    }

                    productoExistente.setFechaActualizacionPrecio(productoDetalles.getFechaActualizacionPrecio());
                    productoExistente.setFichaTecnicaUrl(productoDetalles.getFichaTecnicaUrl());
                    productoExistente.setPesoKg(productoDetalles.getPesoKg());
                    productoExistente.setRequiereAprobacionCredito(productoDetalles.getRequiereAprobacionCredito());
                    productoExistente.setActivo(productoDetalles.getActivo());

                    return productoRepository.save(productoExistente);
                })
                .orElse(null);
    }
}