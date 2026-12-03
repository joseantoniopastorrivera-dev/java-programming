//Autor: JAPR
//Fecha: 03/Dic/2026
//Clase Ranking.java
//Clasificación de jugadores con un mapa de puntos y ordenación por puntos y nombre.

//Carpeta a la que pertenece
package ranking_jugadores;

//Importamos las clases que necesitamos
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

//Nombre de la clase
public class Ranking {

    // 1.Atributos
    private final Map<String, Integer> puntos = new HashMap<>();

    // Criterio de orden: más puntos primero y, si empatan, por nombre de la A a la Z
    private static final Comparator<Map.Entry<String, Integer>> POR_PUNTOS =
            Comparator.comparing((Map.Entry<String, Integer> e) -> e.getValue()).reversed()
                    .thenComparing(Map.Entry::getKey);

    // 4.Métodos
    public void sumarPuntos(String jugador, int p) {
        // merge: si no existe pone p; si existe, suma el valor anterior con p
        puntos.merge(jugador, p, Integer::sum);
    }

    public int getPuntos(String jugador) {
        return puntos.getOrDefault(jugador, 0);
    }

    // MÉTODO ALFABÉTICO: un TreeMap mantiene las claves ordenadas siempre
    public TreeMap<String, Integer> alfabetico() {
        return new TreeMap<>(puntos);
    }

    // MÉTODO TOP: pasamos las entradas a una lista y la ordenamos con el comparador
    public List<Map.Entry<String, Integer>> top(int n) {
        List<Map.Entry<String, Integer>> lista = new ArrayList<>(puntos.entrySet());
        lista.sort(POR_PUNTOS);
        return lista.subList(0, Math.min(n, lista.size()));
    }

    // MÉTODO POSICIÓN
    public int posicion(String jugador) {
        List<Map.Entry<String, Integer>> todos = top(puntos.size());
        for (int i = 0; i < todos.size(); i++) {
            if (todos.get(i).getKey().equals(jugador)) {
                return i + 1;
            }
        }
        return -1;
    }
}
