package com.example.apiAlmacen.entity;

import jakarta.persistence.*;

@Entity
@Table(name="Agricultor")
public class Agricultor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id_agricultor;
    private int id_usuario;
    private String rut;
    private String razon_social;
    private String direccion_predio;
    private double latitud;
    private double longitud;
    private boolean tiene_linea_credito;
    private double monto_credito_maximo;
    private double saldo_credito_disponible;

    public Agricultor() {}

    public int getId_agricultor() {
        return id_agricultor;
    }

    public void setId_agricultor(int id_agricultor) {
        this.id_agricultor = id_agricultor;
    }

    public int getId_usuario() {
        return id_usuario;
    }

    public void setId_usuario(int id_usuario) {
        this.id_usuario = id_usuario;
    }

    public String getRut() {
        return rut;
    }

    public void setRut(String rut) {
        this.rut = rut;
    }

    public String getRazon_social() {
        return razon_social;
    }

    public void setRazon_social(String razon_social) {
        this.razon_social = razon_social;
    }

    public String getDireccion_predio() {
        return direccion_predio;
    }

    public void setDireccion_predio(String direccion_predio) {
        this.direccion_predio = direccion_predio;
    }

    public double getLatitud() {
        return latitud;
    }

    public void setLatitud(double latitud) {
        this.latitud = latitud;
    }

    public double getLongitud() {
        return longitud;
    }

    public void setLongitud(double longitud) {
        this.longitud = longitud;
    }

    public boolean isTiene_linea_credito() {
        return tiene_linea_credito;
    }

    public void setTiene_linea_credito(boolean tiene_linea_credito) {
        this.tiene_linea_credito = tiene_linea_credito;
    }

    public double getMonto_credito_maximo() {
        return monto_credito_maximo;
    }

    public void setMonto_credito_maximo(double monto_credito_maximo) {
        this.monto_credito_maximo = monto_credito_maximo;
    }

    public double getSaldo_credito_disponible() {
        return saldo_credito_disponible;
    }

    public void setSaldo_credito_disponible(double saldo_credito_disponible) {
        this.saldo_credito_disponible = saldo_credito_disponible;
    }
}