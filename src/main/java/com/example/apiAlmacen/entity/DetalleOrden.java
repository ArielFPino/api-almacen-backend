package com.example.apiAlmacen.entity;

import jakarta.persistence.*;

@Entity
@Table(name="Detalle_Orden")
public class DetalleOrden {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id_detalle;
    private int id_orden;
    private int id_producto;
    private int cantidad;
    private double precio_unitario_clp;
    private double precio_unitario_usd;
    private int id_sucursal_origen;

    public DetalleOrden() {}

    public int getId_detalle() {
        return id_detalle;
    }

    public void setId_detalle(int id_detalle) {
        this.id_detalle = id_detalle;
    }

    public int getId_orden() {
        return id_orden;
    }

    public void setId_orden(int id_orden) {
        this.id_orden = id_orden;
    }

    public int getId_producto() {
        return id_producto;
    }

    public void setId_producto(int id_producto) {
        this.id_producto = id_producto;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public double getPrecio_unitario_clp() {
        return precio_unitario_clp;
    }

    public void setPrecio_unitario_clp(double precio_unitario_clp) {
        this.precio_unitario_clp = precio_unitario_clp;
    }

    public double getPrecio_unitario_usd() {
        return precio_unitario_usd;
    }

    public void setPrecio_unitario_usd(double precio_unitario_usd) {
        this.precio_unitario_usd = precio_unitario_usd;
    }

    public int getId_sucursal_origen() {
        return id_sucursal_origen;
    }

    public void setId_sucursal_origen(int id_sucursal_origen) {
        this.id_sucursal_origen = id_sucursal_origen;
    }
}