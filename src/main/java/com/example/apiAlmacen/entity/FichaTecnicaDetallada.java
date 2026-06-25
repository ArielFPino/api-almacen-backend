package com.example.apiAlmacen.entity;

import jakarta.persistence.*;

@Entity
@Table(name="Ficha_Tecnica_Detallada")
public class FichaTecnicaDetallada {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id_ficha;
    private int id_producto;
    private String especificaciones_json;
    private String manual_pdf_url;
    private String video_url;

    public FichaTecnicaDetallada() {}

    public int getId_ficha() {
        return id_ficha;
    }

    public void setId_ficha(int id_ficha) {
        this.id_ficha = id_ficha;
    }

    public int getId_producto() {
        return id_producto;
    }

    public void setId_producto(int id_producto) {
        this.id_producto = id_producto;
    }

    public String getEspecificaciones_json() {
        return especificaciones_json;
    }

    public void setEspecificaciones_json(String especificaciones_json) {
        this.especificaciones_json = especificaciones_json;
    }

    public String getManual_pdf_url() {
        return manual_pdf_url;
    }

    public void setManual_pdf_url(String manual_pdf_url) {
        this.manual_pdf_url = manual_pdf_url;
    }

    public String getVideo_url() {
        return video_url;
    }

    public void setVideo_url(String video_url) {
        this.video_url = video_url;
    }
}