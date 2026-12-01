//Autor: JAPR
//Fecha: 01/Dic/2026
//Clase Urgencias.java
//Cola de urgencias con PriorityQueue: atiende primero al más grave y, si empatan, al que llegó antes.

//Carpeta a la que pertenece
package urgencias_prioridad;

//Importamos las clases que necesitamos
import java.util.ArrayList;
import java.util.Comparator;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.PriorityQueue;

//Nombre de la clase
public class Urgencias {

    // 1.Atributos
    // Ordenamos primero por triaje (orden del enum) y, si empatan, por orden de llegada
    private static final Comparator<Paciente> PRIORIDAD =
            Comparator.comparing(Paciente::getTriaje).thenComparingInt(Paciente::getLlegada);

    // PriorityQueue: poll() siempre saca el "menor" según el Comparator, sin ordenar la cola entera
    private final PriorityQueue<Paciente> cola = new PriorityQueue<>(PRIORIDAD);
    private final Map<Paciente.Triaje, Integer> atendidosPorNivel = new EnumMap<>(Paciente.Triaje.class);
    private int llegadas = 0;

    // 2.Métodos
    // Llega un paciente: le damos su número de llegada
    public void llega(String nombre, Paciente.Triaje triaje) {
        cola.add(new Paciente(nombre, triaje, ++llegadas)); // ++llegadas suma primero y luego usa el valor
    }

    // MÉTODO PARA ATENDER
    public Paciente atender() {
        Paciente p = cola.poll(); // null si la cola está vacía
        if (p == null) {
            throw new NoSuchElementException("No hay pacientes esperando");
        }
        atendidosPorNivel.merge(p.getTriaje(), 1, Integer::sum); // Sumamos 1 a su nivel
        return p;
    }

    // Miramos el siguiente sin sacarlo
    public Paciente siguiente() {
        return cola.peek(); // null si no hay nadie
    }

    // Devolvemos cuántos esperan
    public int enEspera() {
        return cola.size();
    }

    // MÉTODO DE LA LISTA DE ESPERA
    // Un for sobre la PriorityQueue no sale ordenado (por dentro es un montículo, no una lista ordenada).
    // Para verla en orden, la copiamos y vamos sacando de la copia
    public List<Paciente> listaDeEspera() {
        PriorityQueue<Paciente> copia = new PriorityQueue<>(cola);
        List<Paciente> r = new ArrayList<>();
        while (!copia.isEmpty()) {
            r.add(copia.poll());
        }
        return r;
    }

    // 3.Getters
    public Map<Paciente.Triaje, Integer> getAtendidosPorNivel() {
        return atendidosPorNivel;
    }
}
