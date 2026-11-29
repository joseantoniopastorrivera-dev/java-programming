//Autor: JAPR
//Fecha: 29/Nov/2026
//Programa PruebaDiario.java

package diario_personal;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.time.LocalDate;
import java.util.Arrays;

public class PruebaDiario {
    public static void main(String[] args) throws IOException {
        Path f = Files.createTempFile("diario", ".txt");
        Files.delete(f); // Se borra para probar que escribir() lo crea solo
        Diario diario = new Diario(f);

        LocalDate base = LocalDate.of(2026, 12, 29); // Cerca de fin de año para probar el cambio de año
        // Desordenadas a propósito: leerTodas() las ordena
        diario.escribir(new EntradaDiario(base.plusDays(3), "Primer día del año: repaso de Java"));
        diario.escribir(new EntradaDiario(base, "Termino los exámenes"));
        diario.escribir(new EntradaDiario(base.plusDays(1), "Descanso"));
        diario.escribir(new EntradaDiario(base.plusDays(2), "Nochevieja"));
        diario.escribir(new EntradaDiario(base.plusDays(6), "Vuelvo a JAVA con colecciones"));
        diario.escribir(new EntradaDiario(base.plusDays(7), "Ficheros y fechas"));

        // Dos líneas estropeadas a mano: una sin separador y otra con una fecha imposible
        Files.write(f, Arrays.asList("línea sin separador", "2026-02-30|fecha imposible"),
                StandardCharsets.UTF_8, StandardOpenOption.APPEND);

        System.out.println("--- Todas (ordenadas) ---");
        for (EntradaDiario e : diario.leerTodas()) {
            System.out.println("  " + e);
        }
        System.out.println("Líneas descartadas: " + diario.getDescartadas());

        System.out.println("\n--- Buscar \"java\" ---");
        for (EntradaDiario e : diario.buscar("java")) {
            System.out.println("  " + e);
        }

        System.out.println("\n--- Del 30 de diciembre al 1 de enero ---");
        for (EntradaDiario e : diario.entre(LocalDate.of(2026, 12, 30), LocalDate.of(2027, 1, 1))) {
            System.out.println("  " + e);
        }

        System.out.println("\nRacha más larga: " + diario.rachaMasLarga() + " días"); // 29, 30, 31 y 1 → 4

        try {
            new EntradaDiario(base, "texto con | barra");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
        Files.deleteIfExists(f);
    }
}
