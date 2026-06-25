package com.example.apiAlmacen.entity;

import jakarta.persistence.*;
import java.util.Date;

@Entity
@Table(name="Distribuidor_Rural")
public class DistribuidorRural {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id_distribuidor;
    private String nombre;
    private String rut;
    private String api_key;
    private boolean activo;
    private int limite_consultas_diarias;
    private Date fecha_registro;

    public DistribuidorRural() {}

    public int getId_distribuidor() {
        return id_distribuidor;
    }

    public void setId_distribuidor(int id_distribuidor) {
        this.id_distribuidor = id_distribuidor;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getRut() {
        return rut;
    }

    public void setRut(String rut) {
        this.rut = rut;
    }

    public String getApi_key() {
        return api_key;
    }

    public void setApi_key(String api_key) {
        this.api_key = api_key;
    }

    public boolean isActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }

    public int getLimite_consultas_diarias() {
        return limite_consultas_diarias;
    }

    public void setLimite_consultas_diarias(int limite_consultas_diarias) {
        this.limite_consultas_diarias = limite_consultas_diarias;
    }

    public Date getFecha_registro() {
        return fecha_registro;
    }

    public void setFecha_registro(Date fecha_registro) {
        this.fecha_registro = fecha_registro;
    }
}