//Autor: JAPR
//Fecha: 03/Dic/2026
//Clase AgrupadorAnagramas.java
//Agrupa palabras que son anagramas usando como clave sus letras ordenadas.

//Carpeta a la que pertenece
package anagramas_agrupados;

//Importamos las clases que necesitamos
import java.text.Normalizer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

//Nombre de la clase
public class AgrupadorAnagramas {

    // 1.Atributos
    private Map<String, List<String>> grupos = new LinkedHashMap<>(); // Linked: respeta el orden de llegada

    // 4.Métodos
    // MÉTODO DE LA CLAVE: "Roma" -> "amor", "Mora" -> "amor"
    static String clave(String palabra) {
        // Normalizer separa la tilde de la letra y la expresión regular quita las tildes sueltas.
        // La ñ también se separaría (n + virgulilla), así que la cambiamos por '#' antes y la recuperamos después
        String limpia = Normalizer.normalize(palabra.toLowerCase().replace('ñ', '#'), Normalizer.Form.NFD)
                .replaceAll("\\p{M}", "")
                .replace('#', 'ñ');
        char[] letras = limpia.toCharArray();
        Arrays.sort(letras);
        return new String(letras);
    }

    // MÉTODO AGRUPAR
    public Map<String, List<String>> agrupar(List<String> palabras) {
        grupos = new LinkedHashMap<>();
        for (String p : palabras) {
            // computeIfAbsent crea la lista vacía la primera vez que aparece la clave
            grupos.computeIfAbsent(clave(p), k -> new ArrayList<>()).add(p);
        }
        return grupos;
    }

    // MÉTODO QUE FILTRA LOS GRUPOS GRANDES
    public List<List<String>> soloGrupos(int minimo) {
        List<List<String>> resultado = new ArrayList<>();
        for (List<String> g : grupos.values()) {
            if (g.size() >= minimo) {
                resultado.add(g);
            }
        }
        resultado.sort((a, b) -> b.size() - a.size()); // Lambda: de mayor a menor tamaño
        return resultado;
    }
}
