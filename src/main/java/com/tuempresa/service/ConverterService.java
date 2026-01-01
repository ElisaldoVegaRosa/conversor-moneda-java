package com.tuempresa.service;

import com.tuempresa.model.Conversion;

import java.util.Map;

public class ConverterService {

    private Map<String, Double> rates;

    public ConverterService(Map<String, Double> rates) {
        this.rates = rates;
    }

    public Conversion convert(String base, String destino, double monto) {
        double tasa = rates.get(destino);
        return new Conversion(base, destino, monto, tasa);
    }
}
