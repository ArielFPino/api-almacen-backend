package com.example.apiAlmacen.controller;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.io.IOException;
import java.util.Date;
import java.util.List;

import com.example.apiAlmacen.entity.Producto;
import com.example.apiAlmacen.entity.Inventario; // 🌟 IMPORTANTE
import com.example.apiAlmacen.repository.ProductoRepository;
import com.example.apiAlmacen.repository.InventarioRepository; // 🌟 IMPORTANTE
import com.example.apiAlmacen.service.TipoCambioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/productos")
@CrossOrigin(origins = "*")
public class ProductoController {

    @Autowired
    private ProductoRepository productoRepository;

    @Autowired
    private InventarioRepository inventarioRepository; // 🌟 Inyectamos el repositorio de Inventario

    @Autowired
    private TipoCambioService tipoCambioService;

    @GetMapping
    public List<Producto> listarProductos() {
        return productoRepository.findAll();
    }

    @GetMapping("/cotizacion/dolar")
    public Double obtenerDolarActual() {
        return tipoCambioService.obtenerValorDolarActual();
    }

    @GetMapping("/{id}")
    public Producto obtenerProductoPorId(@PathVariable Integer id) {
        return productoRepository.findById(id).orElse(null);
    }

    @PostMapping(consumes = {"multipart/form-data"})
    public Producto guardarProducto(@ModelAttribute Producto producto,
                                    @RequestParam(value = "precioBaseUsd", required = false) Double precioManual,
                                    @RequestParam(value = "imagenArchivo", required = false) MultipartFile archivo) {

        if (producto.getPrecioBaseUsd() == null && precioManual != null) {
            producto.setPrecioBaseUsd(precioManual);
        }

        if (producto.getPrecioBaseUsd() == null) {
            producto.setPrecioBaseUsd(0.0);
        }

        Double valorDolarActual = tipoCambioService.obtenerValorDolarActual();
        producto.setPrecioClpCache(producto.getPrecioBaseUsd() * valorDolarActual);
        producto.setTipoCambioUsado(valorDolarActual);

        if (archivo != null && !archivo.isEmpty()) {
            try {
                byte[] bytes = archivo.getBytes();
                Path ruta = Paths.get("src/main/resources/static/uploads/" + archivo.getOriginalFilename());
                Files.createDirectories(ruta.getParent());
                Files.write(ruta, bytes);

                producto.setImagenUrl("/uploads/" + archivo.getOriginalFilename());
            } catch (IOException e) {
                System.err.println("Error crítico al intentar almacenar la imagen: " + e.getMessage());
                e.printStackTrace();
            }
        }

        producto.setActivo(true);

        // 1. Guardamos primero el producto base
        Producto productoGuardado = productoRepository.save(producto);

        // 2. 🌟 AUTOMATIZACIÓN: Generamos automáticamente su registro inicial en la tabla Inventario
        Inventario nuevoInventario = new Inventario();
        nuevoInventario.setProducto(productoGuardado); // Enlazamos el objeto completo
        nuevoInventario.setCantidadDisponible(productoGuardado.getStock() != null ? productoGuardado.getStock() : 0);
        nuevoInventario.setIdSucursal(1); // 1 = Bodega Central por defecto
        nuevoInventario.setUbicacionAlmacen("Pasillo General A");
        nuevoInventario.setFechaIngreso(new Date());
        nuevoInventario.setLote("LOTE-" + (1000 + (int)(Math.random() * 9000))); // Genera un lote de prueba ficticio

        inventarioRepository.save(nuevoInventario);

        return productoGuardado;
    }
    // 🛠️ REEMPLAZA TU MÉTODO ANTERIOR POR ESTE BORRADO LÓGICO SEGURO
    @DeleteMapping("/{id}")
    public void eliminarProductoCompleto(@PathVariable Integer id) {
        productoRepository.findById(id).ifPresent(producto -> {
            // 1. Eliminamos el registro físico del inventario disponible
            inventarioRepository.findByProducto(producto).ifPresent(inventario -> {
                inventarioRepository.delete(inventario);
                System.out.println("🗑️ Registro de inventario físico removido.");
            });

            // 2. En lugar de borrar el producto de la BD, lo desactivamos de raíz
            producto.setActivo(false);
            producto.setStock(0); // Dejar stock en cero por seguridad
            productoRepository.save(producto);

            System.out.println("📦 Producto #" + id + " desactivado lógicamente por completo del sistema.");
        });
    }
    @PutMapping(value = "/{id}", consumes = {"multipart/form-data"})
    public Producto actualizarProducto(@PathVariable Integer id,
                                       @ModelAttribute Producto productoDetalles,
                                       @RequestParam(value = "precioBaseClp", required = false) Double precioClp,
                                       @RequestParam(value = "imagenArchivo", required = false) MultipartFile archivo) {
        return productoRepository.findById(id)
                .map(productoExistente -> {
                    productoExistente.setNombre(productoDetalles.getNombre());
                    productoExistente.setCategoria(productoDetalles.getCategoria());
                    productoExistente.setDescripcion(productoDetalles.getDescripcion());

                    if (productoDetalles.getStock() != null) {
                        productoExistente.setStock(productoDetalles.getStock());
                    }
                    if (productoDetalles.getPesoKg() != null) {
                        productoExistente.setPesoKg(productoDetalles.getPesoKg());
                    }

                    if (precioClp != null && precioClp > 0) {
                        Double valorDolarActual = tipoCambioService.obtenerValorDolarActual();
                        productoExistente.setPrecioClpCache(precioClp);
                        productoExistente.setPrecioBaseUsd(precioClp / valorDolarActual);
                        productoExistente.setTipoCambioUsado(valorDolarActual);
                    }

                    if (archivo != null && !archivo.isEmpty()) {
                        try {
                            byte[] bytes = archivo.getBytes();
                            Path ruta = Paths.get("src/main/resources/static/uploads/" + archivo.getOriginalFilename());
                            Files.createDirectories(ruta.getParent());
                            Files.write(ruta, bytes);

                            productoExistente.setImagenUrl("/uploads/" + archivo.getOriginalFilename());
                        } catch (IOException e) {
                            System.err.println("Error al actualizar la imagen en bodega: " + e.getMessage());
                        }
                    }

                    // 1. Guardamos los cambios estructurales en el producto
                    Producto productoActualizado = productoRepository.save(productoExistente);

                    // 2. 🌟 SINCRO: Buscamos el inventario enlazado a este producto y actualizamos sus unidades físicas
                    inventarioRepository.findByProducto(productoActualizado).ifPresent(inv -> {
                        inv.setCantidadDisponible(productoActualizado.getStock());
                        inventarioRepository.save(inv);
                    });

                    return productoActualizado;
                })
                .orElse(null);
    }
}