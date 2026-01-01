package com.tuempresa;

import com.tuempresa.api.ExchangeApiService;

import java.util.Scanner;
import java.util.Set;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        ExchangeApiService apiService = new ExchangeApiService();

        String monedaBase = "USD";
        apiService.cargarTasas(monedaBase);

        boolean salir = false;

        while (!salir) {

            System.out.println("\n===== CONVERSOR DE MONEDAS =====");
            System.out.println("1. Convertir moneda");
            System.out.println("2. Cambiar moneda base");
            System.out.println("3. Ver monedas disponibles");
            System.out.println("4. Salir");
            System.out.print("Seleccione una opción: ");

            String input = scanner.nextLine();
            int opcion;

            try {
                opcion = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Debe ingresar un número del menú.");
                continue;
            }

            switch (opcion) {

                case 1 -> {
                    System.out.print("Monto a convertir: ");
                    double monto = scanner.nextDouble();
                    scanner.nextLine();

                    System.out.print("Moneda destino: ");
                    String destino = scanner.nextLine().toUpperCase();

                    double resultado = apiService.convertir(monto, destino);

                    String mensaje = monto + " " + monedaBase +
                            " = " + resultado + " " + destino;

                    System.out.println("\nResultado:");
                    System.out.println(mensaje);

                    HistorialArchivo.guardar(mensaje);
                }

                case 2 -> {
                    System.out.print("Nueva moneda base (ej: USD): ");
                    monedaBase = scanner.nextLine().toUpperCase();
                    apiService.cargarTasas(monedaBase);
                    System.out.println("Moneda base cambiada a " + monedaBase);
                }

                case 3 -> {
                    Set<String> monedas = apiService.obtenerMonedasDisponibles();
                    System.out.println("Monedas disponibles:");
                    monedas.forEach(m -> System.out.print(m + "  "));
                    System.out.println();
                }

                case 4 -> {
                    salir = true;
                    System.out.println("Programa finalizado.");
                }

                default -> System.out.println("Opción inválida.");
            }
        }
    }
}
