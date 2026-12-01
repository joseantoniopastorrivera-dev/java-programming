//Autor: JAPR
//Fecha: 01/Dic/2026
//Clase Clase.java (una actividad con plazas y lista de espera)

package gimnasio;

import java.time.DayOfWeek;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Deque;
import java.util.List;

public class Clase {
    private final String nombre;
    private final DayOfWeek dia; // Enum de java.time: MONDAY, TUESDAY…
    private final int plazas;
    private final List<Socio> inscritos = new ArrayList<>();
    private final Deque<Socio> espera = new ArrayDeque<>(); // Cola FIFO: el primero que llega, el primero que entra

    public Clase(String nombre, DayOfWeek dia, int plazas) {
        if (plazas <= 0) {
            throw new IllegalArgumentException("Una clase necesita al menos una plaza");
        }
        this.nombre = nombre;
        this.dia = dia;
        this.plazas = plazas;
    }

    public String getNombre() { return nombre; }
    public DayOfWeek getDia() { return dia; }
    public int getPlazas() { return plazas; }

    public boolean estaApuntado(Socio s) {
        return inscritos.contains(s) || espera.contains(s);
    }

    public boolean tieneInscrito(Socio s) {
        return inscritos.contains(s);
    }

    // Devuelve true si entra en la clase y false si queda en la lista de espera
    boolean apuntar(Socio s) {
        if (inscritos.size() < plazas) {
            inscritos.add(s);
            return true;
        }
        espera.addLast(s);
        return false;
    }

    // Devuelve el socio que pasa de la espera a la clase, o null si no había nadie esperando
    Socio desapuntar(Socio s) {
        if (espera.remove(s)) {
            return null; // Estaba esperando: solo sale de la cola
        }
        if (!inscritos.remove(s)) {
            throw new IllegalArgumentException(s + " no está en " + nombre);
        }
        Socio entra = espera.pollFirst(); // null si la cola está vacía
        if (entra != null) {
            inscritos.add(entra);
        }
        return entra;
    }

    public double ocupacion() {
        return 100.0 * inscritos.size() / plazas;
    }

    public List<Socio> getInscritos() { return Collections.unmodifiableList(inscritos); }
    public List<Socio> getEspera() { return new ArrayList<>(espera); }
}
