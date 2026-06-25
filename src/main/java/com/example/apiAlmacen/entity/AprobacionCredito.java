package com.example.apiAlmacen.entity;

import jakarta.persistence.*;
import java.util.Date;

@Entity
@Table(name="Aprobacion_Credito")
public class AprobacionCredito {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id_aprobacion;
    private int id_orden;
    private int id_asesor;
    private int id_encargado_cobranzas;
    private Date fecha_aprobacion;
    private double monto_ocupado_credito;
    private String comentarios;

    public AprobacionCredito() {}

    public int getId_aprobacion() {
        return id_aprobacion;
    }

    public void setId_aprobacion(int id_aprobacion) {
        this.id_aprobacion = id_aprobacion;
    }

    public int getId_orden() {
        return id_orden;
    }

    public void setId_orden(int id_orden) {
        this.id_orden = id_orden;
    }

    public int getId_asesor() {
        return id_asesor;
    }

    public void setId_asesor(int id_asesor) {
        this.id_asesor = id_asesor;
    }

    public int getId_encargado_cobranzas() {
        return id_encargado_cobranzas;
    }

    public void setId_encargado_cobranzas(int id_encargado_cobranzas) {
        this.id_encargado_cobranzas = id_encargado_cobranzas;
    }

    public Date getFecha_aprobacion() {
        return fecha_aprobacion;
    }

    public void setFecha_aprobacion(Date fecha_aprobacion) {
        this.fecha_aprobacion = fecha_aprobacion;
    }

    public double getMonto_ocupado_credito() {
        return monto_ocupado_credito;
    }

    public void setMonto_ocupado_credito(double monto_ocupado_credito) {
        this.monto_ocupado_credito = monto_ocupado_credito;
    }

    public String getComentarios() {
        return comentarios;
    }

    public void setComentarios(String comentarios) {
        this.comentarios = comentarios;
    }
}