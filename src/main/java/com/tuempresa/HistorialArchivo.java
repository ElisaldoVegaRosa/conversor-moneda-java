package com.tuempresa;

import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;

public class HistorialArchivo {

    private static final String ARCHIVO = "historial_conversiones.txt";

    public static void guardar(String registro) {
        try (FileWriter writer = new FileWriter(ARCHIVO, true)) {
            writer.write(LocalDateTime.now() + " - " + registro + "\n");
        } catch (IOException e) {
            System.out.println("No se pudo guardar el historial.");
        }
    }
}
