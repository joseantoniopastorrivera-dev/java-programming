//Autor: JAPR
//Fecha: 01/Dic/2026
//Clase Urgencias.java con PriorityQueue

package urgencias_prioridad;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.PriorityQueue;

public class Urgencias {
    // Primero por triaje (orden del enum) y, si empatan, por orden de llegada
    private static final Comparator<Paciente> PRIORIDAD =
            Comparator.comparing(Paciente::getTriaje).thenComparingInt(Paciente::getLlegada);

    // PriorityQueue: poll() siempre saca el "menor" según el Comparator, sin ordenar la cola entera
    private final PriorityQueue<Paciente> cola = new PriorityQueue<>(PRIORIDAD);
    private final Map<Paciente.Triaje, Integer> atendidosPorNivel = new EnumMap<>(Paciente.Triaje.class);
    private int llegadas = 0;

    public void llega(String nombre, Paciente.Triaje triaje) {
        cola.add(new Paciente(nombre, triaje, ++llegadas));
    }

    public Paciente atender() {
        Paciente p = cola.poll(); // null si la cola está vacía
        if (p == null) {
            throw new NoSuchElementException("No hay pacientes esperando");
        }
        atendidosPorNivel.merge(p.getTriaje(), 1, Integer::sum);
        return p;
    }

    public Paciente siguiente() {
        return cola.peek(); // Mira el primero sin sacarlo (null si no hay nadie)
    }

    public int enEspera() {
        return cola.size();
    }

    // Un for sobre la PriorityQueue no sale ordenado (por dentro es un montículo, no una lista ordenada).
    // Para verla en orden se copia y se va sacando de la copia
    public List<Paciente> listaDeEspera() {
        PriorityQueue<Paciente> copia = new PriorityQueue<>(cola);
        List<Paciente> r = new ArrayList<>();
        while (!copia.isEmpty()) {
            r.add(copia.poll());
        }
        return r;
    }

    public Map<Paciente.Triaje, Integer> getAtendidosPorNivel() {
        return atendidosPorNivel;
    }
}
