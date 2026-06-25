package com.example.apiAlmacen.entity;

import jakarta.persistence.*;
import java.util.Date;

@Entity
@Table(name="Pago_Registro")
public class PagoRegistro {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id_pago;
    private int id_orden;
    private double monto;
    private Date fecha_pago;
    private String transaccion_id_externo;
    private String estado_pago;
    private Date webhook_recibido;
    private Integer id_cobranzas_confirma;

    // --- NUEVO CAMPO PARA SOLUCIONAR EL ERROR ---
    @Column(name = "webpay_token") // Mapea al nombre con guion en la DB
    private String webpayToken;   // CamelCase para que el Repository lo encuentre

    public PagoRegistro() {}

    public int getId_pago() {
        return id_pago;
    }

    public void setId_pago(int id_pago) {
        this.id_pago = id_pago;
    }

    public int getId_orden() {
        return id_orden;
    }

    public void setId_orden(int id_orden) {
        this.id_orden = id_orden;
    }

    public double getMonto() {
        return monto;
    }

    public void setMonto(double monto) {
        this.monto = monto;
    }

    public Date getFecha_pago() {
        return fecha_pago;
    }

    public void setFecha_pago(Date fecha_pago) {
        this.fecha_pago = fecha_pago;
    }

    public String getTransaccion_id_externo() {
        return transaccion_id_externo;
    }

    public void setTransaccion_id_externo(String transaccion_id_externo) {
        this.transaccion_id_externo = transaccion_id_externo;
    }

    public String getEstado_pago() {
        return estado_pago;
    }

    public void setEstado_pago(String estado_pago) {
        this.estado_pago = estado_pago;
    }

    public Date getWebhook_recibido() {
        return webhook_recibido;
    }

    public void setWebhook_recibido(Date webhook_recibido) {
        this.webhook_recibido = webhook_recibido;
    }

    public Integer getId_cobranzas_confirma() {
        return id_cobranzas_confirma;
    }

    public void setId_cobranzas_confirma(Integer id_cobranzas_confirma) {
        this.id_cobranzas_confirma = id_cobranzas_confirma;
    }

    // --- GETTER Y SETTER PARA EL CAMPO NUEVO ---
    public String getWebpayToken() {
        return webpayToken;
    }

    public void setWebpayToken(String webpayToken) {
        this.webpayToken = webpayToken;
    }
}