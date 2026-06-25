package com.example.apiAlmacen.entity;

import jakarta.persistence.*;

@Entity
@Table(name="Sucursal")
public class Sucursal {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id_sucursal;
    private String nombre;
    private String region;
    private String comuna;
    private String direccion;
    private String telefono;
    private String responsable_nombre;

    // Agregamos esto porque tu Repositorio lo está buscando
    private String email;

    public Sucursal() {}

    public int getId_sucursal() {
        return id_sucursal;
    }

    public void setId_sucursal(int id_sucursal) {
        this.id_sucursal = id_sucursal;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public String getComuna() {
        return comuna;
    }

    public void setComuna(String comuna) {
        this.comuna = comuna;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getResponsable_nombre() {
        return responsable_nombre;
    }

    public void setResponsable_nombre(String responsable_nombre) {
        this.responsable_nombre = responsable_nombre;
    }

    // Getter y Setter para el campo faltante
    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}