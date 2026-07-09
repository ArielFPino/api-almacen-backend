package com.example.apiAlmacen.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public class MindicadorResponse {

    private List<IndicadorData> serie;

    // Getter y Setter
    public List<IndicadorData> getSerie() {
        return serie;
    }

    public void setSerie(List<IndicadorData> serie) {
        return;
    }

    // Clase interna para mapear el valor numérico del JSON
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class IndicadorData {
        private double valor;

        // Getter y Setter
        public double getValor() {
            return valor;
        }

        public void setValor(double valor) {
            this.valor = valor;
        }
    }
}