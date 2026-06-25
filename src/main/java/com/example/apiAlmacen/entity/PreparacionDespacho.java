package com.example.apiAlmacen.entity;

import jakarta.persistence.*;
import java.util.Date;

@Entity
@Table(name="Preparacion_Despacho")
public class PreparacionDespacho {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id_preparacion;
    private int id_orden;
    private int id_jefe_almacen;
    private Date fecha_preparacion;
    private Date fecha_carga_camion;
    private String numero_guia;
    private String observaciones;

    public PreparacionDespacho() {}

    public int getId_preparacion() {
        return id_preparacion;
    }

    public void setId_preparacion(int id_preparacion) {
        this.id_preparacion = id_preparacion;
    }

    public int getId_orden() {
        return id_orden;
    }

    public void setId_orden(int id_orden) {
        this.id_orden = id_orden;
    }

    public int getId_jefe_almacen() {
        return id_jefe_almacen;
    }

    public void setId_jefe_almacen(int id_jefe_almacen) {
        this.id_jefe_almacen = id_jefe_almacen;
    }

    public Date getFecha_preparacion() {
        return fecha_preparacion;
    }

    public void setFecha_preparacion(Date fecha_preparacion) {
        this.fecha_preparacion = fecha_preparacion;
    }

    public Date getFecha_carga_camion() {
        return fecha_carga_camion;
    }

    public void setFecha_carga_camion(Date fecha_carga_camion) {
        this.fecha_carga_camion = fecha_carga_camion;
    }

    public String getNumero_guia() {
        return numero_guia;
    }

    public void setNumero_guia(String numero_guia) {
        this.numero_guia = numero_guia;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }
}