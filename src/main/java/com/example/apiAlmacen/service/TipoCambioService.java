package com.example.apiAlmacen.service;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import java.util.List;
import java.util.Map;

@Service
public class TipoCambioService {

    // URL oficial de la API gratuita de indicadores chilenos
    private final String API_URL = "https://mindicador.cl/api/dolar";

    public Double obtenerValorDolarActual() {
        RestTemplate restTemplate = new RestTemplate();
        try {
            // Hacemos la petición GET a la API
            Map<String, Object> respuesta = restTemplate.getForObject(API_URL, Map.class);

            // Navegamos por el JSON para extraer el valor exacto del día
            List<Map<String, Object>> serie = (List<Map<String, Object>>) respuesta.get("serie");
            if (serie != null && !serie.isEmpty()) {
                return Double.parseDouble(serie.get(0).get("valor").toString());
            }
        } catch (Exception e) {
            System.err.println("Error al conectar con API de moneda: " + e.getMessage());
        }
        // Valor de respaldo (fallback) por si la API externa falla
        return 920.50;
    }
}