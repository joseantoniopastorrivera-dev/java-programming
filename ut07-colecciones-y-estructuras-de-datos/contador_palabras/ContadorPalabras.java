//Autor: JAPR
//Fecha: 29/Nov/2026
//Clase ContadorPalabras.java
//Cuenta cuántas veces aparece cada palabra de un texto, saca las más frecuentes y las agrupa por longitud.

//Carpeta a la que pertenece
package contador_palabras;

//Importamos las clases que necesitamos
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;

//Nombre de la clase
public final class ContadorPalabras {

    // 1.Constructor
    // Lo hacemos privado porque la clase solo tiene métodos static y no queremos crear objetos
    private ContadorPalabras() { }

    // 2.Métodos
    // MÉTODO PARA CONTAR LAS PALABRAS
    public static Map<String, Integer> contar(String texto) {
        // Creamos el mapa: palabra → número de veces
        Map<String, Integer> cuenta = new HashMap<>();
        // Pasamos el texto a minúsculas y lo partimos por todo lo que no sea letra
        // [^\\p{L}]+: uno o más caracteres que NO son letras (\\p{L} incluye á, ñ, ü…)
        for (String palabra : texto.toLowerCase().split("[^\\p{L}]+")) {
            if (palabra.isEmpty()) {
                continue; // Saltamos la cadena vacía que deja split si el texto empieza por un separador
            }
            // Sumamos la palabra con merge (Java 8): si no está, pone 1; si está, suma 1 al valor actual
            cuenta.merge(palabra, 1, Integer::sum);
        }
        return cuenta;
    }

    // MÉTODO PARA SACAR LAS N MÁS FRECUENTES
    public static List<Map.Entry<String, Integer>> masFrecuentes(Map<String, Integer> cuenta, int n) {
        // Pasamos las entradas del mapa a una lista para poder ordenarlas
        List<Map.Entry<String, Integer>> entradas = new ArrayList<>(cuenta.entrySet());
        // Ordenamos primero por valor de mayor a menor y, si empatan, por la palabra en orden alfabético
        entradas.sort((a, b) -> {
            int porValor = Integer.compare(b.getValue(), a.getValue()); // Ponemos b antes que a para que sea descendente
            return porValor != 0 ? porValor : a.getKey().compareTo(b.getKey());
        });
        // Devolvemos solo las n primeras. subList es una vista de un trozo de la lista
        // y usamos Math.min por si hay menos de n palabras
        return entradas.subList(0, Math.min(n, entradas.size()));
    }

    // MÉTODO PARA AGRUPAR LAS PALABRAS POR LONGITUD
    public static TreeMap<Integer, TreeSet<String>> porLongitud(Map<String, Integer> cuenta) {
        // Creamos el mapa: número de letras → palabras ordenadas
        TreeMap<Integer, TreeSet<String>> grupos = new TreeMap<>();
        // Recorremos las palabras distintas
        for (String palabra : cuenta.keySet()) {
            // computeIfAbsent: si no hay grupo para esa longitud lo crea, y después añadimos la palabra
            grupos.computeIfAbsent(palabra.length(), k -> new TreeSet<>()).add(palabra);
        }
        return grupos;
    }
}
