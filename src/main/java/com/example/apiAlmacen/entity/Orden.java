package com.example.apiAlmacen.entity;

import jakarta.persistence.*;
import java.util.Date;

@Entity
@Table(name="Orden")
public class Orden {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_orden")
    private int idOrden;

    @Column(name = "id_agricultor")
    private int idAgricultor;

    @Column(name = "id_asesor_asignado")
    private Integer idAsesorAsignado;

    @Column(name = "fecha_creacion")
    private Date fechaCreacion;

    private String estado;

    @Column(name = "tipo_entrega")
    private String tipoEntrega;

    @Column(name = "id_sucursal_retiro")
    private Integer idSucursalRetiro;

    @Column(name = "direccion_despacho")
    private String direccionDespacho;

    @Column(name = "fecha_programada_retiro")
    private Date fechaProgramadaRetiro;

    @Column(name = "metodo_pago")
    private String metodoPago;

    @Column(name = "total_clp")
    private double totalClp;

    @Column(name = "total_usd_base")
    private double totalUsdBase;

    @Column(name = "tipo_cambio_aplicado")
    private double tipoCambioAplicado;

    @Column(name = "webpay_token")
    private String webpayToken;

    @Column(name = "webpay_status")
    private String webpayStatus;

    @Column(name = "webpay_callback_recibido")
    private boolean webpayCallbackRecibido;

    public Orden() {}

    public int getIdOrden() {
        return idOrden;
    }

    public void setIdOrden(int idOrden) {
        this.idOrden = idOrden;
    }

    public int getIdAgricultor() {
        return idAgricultor;
    }

    public void setIdAgricultor(int idAgricultor) {
        this.idAgricultor = idAgricultor;
    }

    public Integer getIdAsesorAsignado() {
        return idAsesorAsignado;
    }

    public void setIdAsesorAsignado(Integer idAsesorAsignado) {
        this.idAsesorAsignado = idAsesorAsignado;
    }

    public Date getFechaCreacion() {
        return fechaCreacion;
    }

    public void setFechaCreacion(Date fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getTipoEntrega() {
        return tipoEntrega;
    }

    public void setTipoEntrega(String tipoEntrega) {
        this.tipoEntrega = tipoEntrega;
    }

    public Integer getIdSucursalRetiro() {
        return idSucursalRetiro;
    }

    public void setIdSucursalRetiro(Integer idSucursalRetiro) {
        this.idSucursalRetiro = idSucursalRetiro;
    }

    public String getDireccionDespacho() {
        return direccionDespacho;
    }

    public void setDireccionDespacho(String direccionDespacho) {
        this.direccionDespacho = direccionDespacho;
    }

    public Date getFechaProgramadaRetiro() {
        return fechaProgramadaRetiro;
    }

    public void setFechaProgramadaRetiro(Date fechaProgramadaRetiro) {
        this.fechaProgramadaRetiro = fechaProgramadaRetiro;
    }

    public String getMetodoPago() {
        return metodoPago;
    }

    public void setMetodoPago(String metodoPago) {
        this.metodoPago = metodoPago;
    }

    public double getTotalClp() {
        return totalClp;
    }

    public void setTotalClp(double totalClp) {
        this.totalClp = totalClp;
    }

    public double getTotalUsdBase() {
        return totalUsdBase;
    }

    public void setTotalUsdBase(double totalUsdBase) {
        this.totalUsdBase = totalUsdBase;
    }

    public double getTipoCambioAplicado() {
        return tipoCambioAplicado;
    }

    public void setTipoCambioAplicado(double tipoCambioAplicado) {
        this.tipoCambioAplicado = tipoCambioAplicado;
    }

    public String getWebpayToken() {
        return webpayToken;
    }

    public void setWebpayToken(String webpayToken) {
        this.webpayToken = webpayToken;
    }

    public String getWebpayStatus() {
        return webpayStatus;
    }

    public void setWebpayStatus(String webpayStatus) {
        this.webpayStatus = webpayStatus;
    }

    public boolean isWebpayCallbackRecibido() {
        return webpayCallbackRecibido;
    }

    public void setWebpayCallbackRecibido(boolean webpayCallbackRecibido) {
        this.webpayCallbackRecibido = webpayCallbackRecibido;
    }
}