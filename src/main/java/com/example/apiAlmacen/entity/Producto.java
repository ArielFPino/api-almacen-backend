package com.example.apiAlmacen.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "producto")
public class Producto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idProducto;

    @Column(name = "codigo_producto", nullable = false)
    private String codigoProducto;

    private String nombre;
    private String categoria;
    private String descripcion;

    @Column(name = "precio_base_usd", nullable = false)
    private Double precioBaseUsd;

    @Column(name = "precio_clp_cache")
    private Double precioClpCache;

    @Column(name = "tipo_cambio_usado")
    private Double tipoCambioUsado;

    @Column(name = "fecha_actualizacion_precio")
    private LocalDateTime fechaActualizacionPrecio;

    @Column(name = "ficha_tecnica_url")
    private String fichaTecnicaUrl;

    @Column(name = "peso_kg")
    private Double pesoKg;

    @Column(name = "imagen_url")
    private String imagenUrl;

    @Column(name = "requiere_aprobacion_credito")
    private Boolean requiereAprobacionCredito;

    private Boolean activo;

    // 🌟 NUEVO CAMPO: Agregado para el control de inventario de bodega
    @Column(name = "stock")
    private Integer stock;

    // --- CONSTRUCTOR ---
    public Producto() {
    }

    // --- GETTERS Y SETTERS ---
    public Integer getIdProducto() { return this.idProducto; }
    public void setIdProducto(Integer idProducto) { this.idProducto = idProducto; }

    public String getCodigoProducto() { return codigoProducto; }
    public void setCodigoProducto(String codigoProducto) { this.codigoProducto = codigoProducto; }

    public String getNombre() { return this.nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getCategoria() { return this.categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }

    public String getDescripcion() { return this.descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public Double getPrecioBaseUsd() { return precioBaseUsd; }
    public void setPrecioBaseUsd(Double precioBaseUsd) { this.precioBaseUsd = precioBaseUsd; }

    public Double getPrecioClpCache() { return this.precioClpCache; }
    public void setPrecioClpCache(Double precioClpCache) { this.precioClpCache = precioClpCache; }

    public Double getTipoCambioUsado() { return tipoCambioUsado; }
    public void setTipoCambioUsado(Double tipoCambioUsado) { this.tipoCambioUsado = tipoCambioUsado; }

    public LocalDateTime getFechaActualizacionPrecio() { return fechaActualizacionPrecio; }
    public void setFechaActualizacionPrecio(LocalDateTime fechaActualizacionPrecio) { this.fechaActualizacionPrecio = fechaActualizacionPrecio; }

    public String getFichaTecnicaUrl() { return this.fichaTecnicaUrl; }
    public void setFichaTecnicaUrl(String fichaTecnicaUrl) { this.fichaTecnicaUrl = fichaTecnicaUrl; }

    public Double getPesoKg() { return pesoKg; }
    public void setPesoKg(Double pesoKg) { this.pesoKg = pesoKg; }

    public String getImagenUrl() { return this.imagenUrl; }
    public void setImagenUrl(String imagenUrl) { this.imagenUrl = imagenUrl; }

    public Boolean getRequiereAprobacionCredito() { return requiereAprobacionCredito; }
    public void setRequiereAprobacionCredito(Boolean requiereAprobacionCredito) { this.requiereAprobacionCredito = requiereAprobacionCredito; }

    public Boolean getActivo() { return activo; }
    public void setActivo(Boolean activo) { this.activo = activo; }

    // 🌟 MÉTODOS ACCESORES NUEVOS: Esenciales para que ProductoController compile
    public Integer getStock() { return this.stock; }
    public void setStock(Integer stock) { this.stock = stock; }
}