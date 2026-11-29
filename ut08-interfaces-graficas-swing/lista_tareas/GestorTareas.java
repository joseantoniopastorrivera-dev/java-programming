//Autor: JAPR
//Fecha: 29/Nov/2026
//Lógica GestorTareas.java (sin Swing)

package lista_tareas;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class GestorTareas {
    // Primero por prioridad (orden del enum: ALTA < MEDIA < BAJA) y luego por llegada
    private static final Comparator<Tarea> ORDEN =
            Comparator.comparing(Tarea::getPrioridad).thenComparingInt(Tarea::getOrden);

    private final List<Tarea> tareas = new ArrayList<>();

    public Tarea anadir(String texto, Tarea.Prioridad prioridad) {
        Tarea t = new Tarea(texto, prioridad); // Si el texto está vacío, la excepción sale de aquí
        tareas.add(t);
        tareas.sort(ORDEN); // Se reordena en cada alta: la lista siempre está lista para mostrarse
        return t;
    }

    public void marcarHecha(int indice) {
        if (indice < 0 || indice >= tareas.size()) {
            throw new IndexOutOfBoundsException("No hay ninguna tarea en la posición " + indice);
        }
        tareas.get(indice).marcarHecha();
    }

    // removeIf (Java 8) recibe una condición y borra los elementos que la cumplen
    public int borrarHechas() {
        int antes = tareas.size();
        tareas.removeIf(Tarea::isHecha);
        return antes - tareas.size(); // Cuántas se han borrado
    }

    public int pendientes() {
        int n = 0;
        for (Tarea t : tareas) {
            if (!t.isHecha()) {
                n++;
            }
        }
        return n;
    }

    public List<Tarea> getTareas() {
        return Collections.unmodifiableList(tareas);
    }
}
