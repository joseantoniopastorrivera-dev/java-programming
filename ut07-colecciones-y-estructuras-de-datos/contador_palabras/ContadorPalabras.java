//Autor: JAPR
//Fecha: 29/Nov/2026
//Clase ContadorPalabras.java

package contador_palabras;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;

public final class ContadorPalabras {

    private ContadorPalabras() { }

    public static Map<String, Integer> contar(String texto) {
        Map<String, Integer> cuenta = new HashMap<>();
        // [^\\p{L}]+: uno o más caracteres que NO son letras (\\p{L} incluye á, ñ, ü…)
        for (String palabra : texto.toLowerCase().split("[^\\p{L}]+")) {
            if (palabra.isEmpty()) {
                continue; // split deja una cadena vacía si el texto empieza por un separador
            }
            // merge (Java 8): si no está, pone 1; si está, suma 1 al valor actual
            cuenta.merge(palabra, 1, Integer::sum);
        }
        return cuenta;
    }

    public static List<Map.Entry<String, Integer>> masFrecuentes(Map<String, Integer> cuenta, int n) {
        List<Map.Entry<String, Integer>> entradas = new ArrayList<>(cuenta.entrySet());
        // Primero por valor de mayor a menor; si empatan, por clave en orden alfabético
        entradas.sort((a, b) -> {
            int porValor = Integer.compare(b.getValue(), a.getValue()); // b antes que a: orden descendente
            return porValor != 0 ? porValor : a.getKey().compareTo(b.getKey());
        });
        // subList: vista de un trozo de la lista. Math.min por si hay menos de n palabras
        return entradas.subList(0, Math.min(n, entradas.size()));
    }

    public static TreeMap<Integer, TreeSet<String>> porLongitud(Map<String, Integer> cuenta) {
        TreeMap<Integer, TreeSet<String>> grupos = new TreeMap<>();
        for (String palabra : cuenta.keySet()) {
            // computeIfAbsent: si no hay grupo para esa longitud, lo crea; después devuelve el grupo
            grupos.computeIfAbsent(palabra.length(), k -> new TreeSet<>()).add(palabra);
        }
        return grupos;
    }
}
