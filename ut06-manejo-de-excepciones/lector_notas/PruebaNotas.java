//Autor: JAPR
//Fecha: 01/Dic/2026
//Programa PruebaNotas.java

package lector_notas;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

public class PruebaNotas {
    public static void main(String[] args) {
        // Texto de ejemplo con nombres inventados y errores a propósito
        List<String> texto = Arrays.asList(
                "# Notas de la UT06",
                "Ana;8,5",
                "Luis;4.75",
                "Marta 9",            // Falta el ;
                ";7",                 // Sin nombre
                "Pedro;siete",        // No es un número
                "Eva;11",             // Fuera de rango
                "",
                "Sara;10",
                "Luis;5",             // Repetido: se queda este 5
                "Raúl;NaN",           // parseDouble lo acepta, pero no es una nota
                "Irene; 6 ");

        LectorNotas.Resultado r = LectorNotas.leer(texto);

        System.out.println("--- Notas válidas ---");
        for (Map.Entry<String, Double> e : r.getNotas().entrySet()) {
            System.out.printf("  %-6s %5.2f%n", e.getKey(), e.getValue());
        }
        System.out.println("\n--- Errores (" + r.getErrores().size() + ") ---");
        for (NotaInvalidaException e : r.getErrores()) {
            System.out.println("  " + e.getMessage() + (e.getCause() != null ? "  [causa: " + e.getCause().getClass().getSimpleName() + "]" : ""));
        }
        System.out.println("\n--- Avisos ---");
        for (String a : r.getAvisos()) {
            System.out.println("  " + a);
        }
        System.out.printf("%nMedia: %.2f | aprobados: %d | suspensos: %d | mejor nota: %s%n",
                r.media(), r.aprobados(), r.suspensos(), r.mejor());
    }
}
