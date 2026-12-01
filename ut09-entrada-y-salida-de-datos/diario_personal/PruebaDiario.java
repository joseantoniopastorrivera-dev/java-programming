//Autor: JAPR
//Fecha: 29/Nov/2026
//Clase PruebaDiario.java
//Prueba el diario en un fichero temporal: escribir, leer ordenado, líneas rotas, buscar, filtrar y racha.

//Carpeta a la que pertenece
package diario_personal;

//Importamos las clases que necesitamos
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.time.LocalDate;
import java.util.Arrays;

//Nombre de la clase
public class PruebaDiario {

    // Método main o puerta de entrada
    public static void main(String[] args) throws IOException {

        // Creamos el diario en un fichero temporal
        Path f = Files.createTempFile("diario", ".txt");
        Files.delete(f); // Lo borramos para probar que escribir() lo crea solo
        Diario diario = new Diario(f);

        // Escribimos las entradas, desordenadas a propósito: leerTodas() las ordena
        LocalDate base = LocalDate.of(2026, 12, 29); // Cerca de fin de año para probar el cambio de año
        diario.escribir(new EntradaDiario(base.plusDays(3), "Primer día del año: repaso de Java"));
        diario.escribir(new EntradaDiario(base, "Termino los exámenes"));
        diario.escribir(new EntradaDiario(base.plusDays(1), "Descanso"));
        diario.escribir(new EntradaDiario(base.plusDays(2), "Nochevieja"));
        diario.escribir(new EntradaDiario(base.plusDays(6), "Vuelvo a JAVA con colecciones"));
        diario.escribir(new EntradaDiario(base.plusDays(7), "Ficheros y fechas"));

        // Estropeamos dos líneas a mano: una sin separador y otra con una fecha imposible
        Files.write(f, Arrays.asList("línea sin separador", "2026-02-30|fecha imposible"),
                StandardCharsets.UTF_8, StandardOpenOption.APPEND);

        // Mostramos todas
        System.out.println("--- Todas (ordenadas) ---");
        for (EntradaDiario e : diario.leerTodas()) {
            System.out.println("  " + e);
        }
        System.out.println("Líneas descartadas: " + diario.getDescartadas());

        // Buscamos una palabra
        System.out.println("\n--- Buscar \"java\" ---");
        for (EntradaDiario e : diario.buscar("java")) {
            System.out.println("  " + e);
        }

        // Filtramos entre dos fechas
        System.out.println("\n--- Del 30 de diciembre al 1 de enero ---");
        for (EntradaDiario e : diario.entre(LocalDate.of(2026, 12, 30), LocalDate.of(2027, 1, 1))) {
            System.out.println("  " + e);
        }

        System.out.println("\nRacha más larga: " + diario.rachaMasLarga() + " días"); // 29, 30, 31 y 1 → 4

        // Probamos el error de un texto con barra
        try {
            new EntradaDiario(base, "texto con | barra");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }

        // Borramos el fichero temporal
        Files.deleteIfExists(f);
    }
}
