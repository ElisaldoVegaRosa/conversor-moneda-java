package com.tuempresa.model;

public class Conversion {

    private String base;
    private String destino;
    private double monto;
    private double tasa;
    private double resultado;

    public Conversion(String base, String destino, double monto, double tasa) {
        this.base = base;
        this.destino = destino;
        this.monto = monto;
        this.tasa = tasa;
        this.resultado = monto * tasa;
    }

    @Override
    public String toString() {
        return base + " -> " + destino +
                " | Monto: " + monto +
                " | Tasa: " + tasa +
                " | Total: " + resultado;
    }
}
