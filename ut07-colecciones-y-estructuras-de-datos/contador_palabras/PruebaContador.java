//Autor: JAPR
//Fecha: 29/Nov/2026
//Clase PruebaContador.java
//Analiza un texto de ejemplo: palabras distintas, total, las más frecuentes, orden alfabético y por longitud.

//Carpeta a la que pertenece
package contador_palabras;

//Importamos las clases que necesitamos
import java.util.Map;
import java.util.TreeMap;

//Nombre de la clase
public class PruebaContador {

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Texto propio de ejemplo
        String texto = "Programar es pensar. Pensar antes de programar, y programar después de pensar. "
                + "El código se lee más veces de las que se escribe: escribe código claro. ¡Año nuevo, código nuevo!";

        // Contamos las palabras
        Map<String, Integer> cuenta = ContadorPalabras.contar(texto);
        System.out.println("Palabras distintas: " + cuenta.size());

        // Sumamos todas las apariciones
        int total = 0;
        for (int veces : cuenta.values()) { // Unboxing: Integer → int automáticamente
            total += veces;
        }
        System.out.println("Palabras en total: " + total);

        // Mostramos las 5 más frecuentes
        System.out.println("\n--- Las 5 más frecuentes ---");
        for (Map.Entry<String, Integer> e : ContadorPalabras.masFrecuentes(cuenta, 5)) {
            System.out.println("  " + e.getKey() + ": " + e.getValue());
        }

        // Mostramos todas en orden alfabético
        System.out.println("\n--- Todas en orden alfabético (TreeMap) ---");
        System.out.println(new TreeMap<>(cuenta)); // Al copiarlo en un TreeMap se ordena por clave

        // Mostramos las palabras agrupadas por longitud
        System.out.println("\n--- Agrupadas por longitud ---");
        for (Map.Entry<Integer, ?> e : ContadorPalabras.porLongitud(cuenta).entrySet()) { // ?: comodín, cualquier tipo
            System.out.println("  " + e.getKey() + " letras: " + e.getValue());
        }
    }
}
