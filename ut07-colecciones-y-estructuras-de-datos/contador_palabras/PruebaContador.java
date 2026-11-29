//Autor: JAPR
//Fecha: 29/Nov/2026
//Programa PruebaContador.java

package contador_palabras;

import java.util.Map;
import java.util.TreeMap;

public class PruebaContador {
    public static void main(String[] args) {
        // Texto propio de ejemplo
        String texto = "Programar es pensar. Pensar antes de programar, y programar después de pensar. "
                + "El código se lee más veces de las que se escribe: escribe código claro. ¡Año nuevo, código nuevo!";

        Map<String, Integer> cuenta = ContadorPalabras.contar(texto);
        System.out.println("Palabras distintas: " + cuenta.size());

        int total = 0;
        for (int veces : cuenta.values()) { // Unboxing: Integer → int automáticamente
            total += veces;
        }
        System.out.println("Palabras en total: " + total);

        System.out.println("\n--- Las 5 más frecuentes ---");
        for (Map.Entry<String, Integer> e : ContadorPalabras.masFrecuentes(cuenta, 5)) {
            System.out.println("  " + e.getKey() + ": " + e.getValue());
        }

        System.out.println("\n--- Todas en orden alfabético (TreeMap) ---");
        System.out.println(new TreeMap<>(cuenta)); // Copiar en un TreeMap lo ordena por clave

        System.out.println("\n--- Agrupadas por longitud ---");
        for (Map.Entry<Integer, ?> e : ContadorPalabras.porLongitud(cuenta).entrySet()) { // ?: comodín, cualquier tipo
            System.out.println("  " + e.getKey() + " letras: " + e.getValue());
        }
    }
}
