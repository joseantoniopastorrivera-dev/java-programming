//Autor: JAPR
//Fecha: 29/Nov/2026
//Clase GestorTareas.java
//Lógica de la lista de tareas (sin Swing): añadir ordenando por prioridad, marcar hechas y borrarlas.

//Carpeta a la que pertenece
package lista_tareas;

//Importamos las clases que necesitamos
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

//Nombre de la clase
public class GestorTareas {

    // 1.Atributos
    // Ordenamos primero por prioridad (orden del enum: ALTA < MEDIA < BAJA) y luego por llegada
    private static final Comparator<Tarea> ORDEN =
            Comparator.comparing(Tarea::getPrioridad).thenComparingInt(Tarea::getOrden);

    private final List<Tarea> tareas = new ArrayList<>();

    // 2.Métodos
    // Añadimos una tarea
    public Tarea anadir(String texto, Tarea.Prioridad prioridad) {
        Tarea t = new Tarea(texto, prioridad); // Si el texto está vacío, la excepción sale de aquí
        tareas.add(t);
        tareas.sort(ORDEN); // Reordenamos en cada alta: así la lista siempre está lista para mostrarse
        return t;
    }

    // Marcamos una tarea como hecha
    public void marcarHecha(int indice) {
        if (indice < 0 || indice >= tareas.size()) {
            throw new IndexOutOfBoundsException("No hay ninguna tarea en la posición " + indice);
        }
        tareas.get(indice).marcarHecha();
    }

    // Borramos las hechas. removeIf (Java 8) recibe una condición y borra los elementos que la cumplen
    public int borrarHechas() {
        int antes = tareas.size();
        tareas.removeIf(Tarea::isHecha);
        return antes - tareas.size(); // Devolvemos cuántas se han borrado
    }

    // Contamos las pendientes
    public int pendientes() {
        int n = 0;
        for (Tarea t : tareas) {
            if (!t.isHecha()) {
                n++;
            }
        }
        return n;
    }

    // 3.Getters
    public List<Tarea> getTareas() {
        return Collections.unmodifiableList(tareas);
    }
}
