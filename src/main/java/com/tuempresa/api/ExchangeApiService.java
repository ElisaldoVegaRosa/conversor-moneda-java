package com.tuempresa.api;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Map;
import java.util.Set;

public class ExchangeApiService {

    private static final String API_URL =
            "https://api.exchangerate-api.com/v4/latest/";

    private Map<String, Double> tasas;

    // 1️⃣ Cargar tasas desde la API
    public void cargarTasas(String monedaBase) {
        try {
            URL url = new URL(API_URL + monedaBase);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");

            JsonObject json = JsonParser
                    .parseReader(new InputStreamReader(conn.getInputStream()))
                    .getAsJsonObject();

            JsonObject ratesObject = json.getAsJsonObject("rates");

            tasas = ratesObject
                    .entrySet()
                    .stream()
                    .collect(
                            java.util.stream.Collectors.toMap(
                                    Map.Entry::getKey,
                                    e -> e.getValue().getAsDouble()
                            )
                    );

        } catch (Exception e) {
            throw new RuntimeException("Error al conectar con la API", e);
        }
    }

    // 2️⃣ Obtener monedas disponibles
    public Set<String> obtenerMonedasDisponibles() {
        return tasas.keySet();
    }

    // 3️⃣ Convertir monto
    public double convertir(double monto, String monedaDestino) {
        if (!tasas.containsKey(monedaDestino)) {
            throw new IllegalArgumentException("Moneda no válida");
        }
        return monto * tasas.get(monedaDestino);
    }
}
