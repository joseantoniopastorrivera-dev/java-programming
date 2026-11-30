//Autor: JAPR
//Fecha: 30/Nov/2026
//Clase Grafo.java (lista de adyacencia y BFS)

package grafo_rutas;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;

public class Grafo {
    // Cada ciudad → conjunto de ciudades conectadas directamente. TreeMap/TreeSet: salidas ordenadas
    private final Map<String, Set<String>> adyacencia = new TreeMap<>();

    public void anadirConexion(String a, String b) {
        if (a.equals(b)) {
            throw new IllegalArgumentException("Una ciudad no se conecta consigo misma: " + a);
        }
        // computeIfAbsent: crea el conjunto la primera vez que aparece la ciudad
        adyacencia.computeIfAbsent(a, k -> new TreeSet<>()).add(b);
        adyacencia.computeIfAbsent(b, k -> new TreeSet<>()).add(a); // No dirigido: en los dos sentidos
    }

    public Set<String> vecinas(String ciudad) {
        Set<String> v = adyacencia.get(ciudad);
        if (v == null) {
            throw new IllegalArgumentException("Ciudad desconocida: " + ciudad);
        }
        return Collections.unmodifiableSet(v);
    }

    // BFS: explora por "capas" (primero las ciudades a 1 tramo, luego a 2…), así la primera vez que
    // se llega al destino es por el camino con menos tramos
    public List<String> caminoMasCorto(String origen, String destino) {
        vecinas(origen);  // Lanza el error si alguna no existe
        vecinas(destino);
        Map<String, String> anterior = new HashMap<>(); // ciudad → desde dónde se llegó
        Queue<String> cola = new ArrayDeque<>();
        cola.add(origen);
        anterior.put(origen, null); // Marca el origen como visitado
        while (!cola.isEmpty()) {
            String actual = cola.poll();
            if (actual.equals(destino)) {
                break;
            }
            for (String v : adyacencia.get(actual)) {
                if (!anterior.containsKey(v)) { // No visitada todavía
                    anterior.put(v, actual);
                    cola.add(v);
                }
            }
        }
        if (!anterior.containsKey(destino)) {
            return Collections.emptyList(); // No hay camino
        }
        // Se reconstruye hacia atrás, desde el destino, añadiendo al principio
        LinkedList<String> camino = new LinkedList<>();
        for (String c = destino; c != null; c = anterior.get(c)) {
            camino.addFirst(c);
        }
        return camino;
    }

    public Set<String> alcanzables(String origen) {
        vecinas(origen); // Lanza el error si la ciudad no existe
        Set<String> visitadas = new TreeSet<>();
        Queue<String> cola = new ArrayDeque<>();
        cola.add(origen);
        visitadas.add(origen);
        while (!cola.isEmpty()) {
            for (String v : adyacencia.get(cola.poll())) {
                if (visitadas.add(v)) { // add devuelve false si ya estaba: evita volver a encolarla
                    cola.add(v);
                }
            }
        }
        return visitadas;
    }

    // Cada ciudad no visitada empieza un grupo nuevo con todas las que alcanza
    public List<Set<String>> componentes() {
        List<Set<String>> grupos = new ArrayList<>();
        Set<String> vistas = new TreeSet<>();
        for (String ciudad : adyacencia.keySet()) {
            if (!vistas.contains(ciudad)) {
                Set<String> grupo = alcanzables(ciudad);
                grupos.add(grupo);
                vistas.addAll(grupo);
            }
        }
        return grupos;
    }
}
