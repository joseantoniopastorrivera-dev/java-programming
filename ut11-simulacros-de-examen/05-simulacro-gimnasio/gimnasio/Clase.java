//Autor: JAPR
//Fecha: 01/Dic/2026
//Clase Clase.java
//Una actividad del gimnasio con plazas limitadas y lista de espera: al darse uno de baja entra el primero que espera.

//Carpeta a la que pertenece
package gimnasio;

//Importamos las clases que necesitamos
import java.time.DayOfWeek;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Deque;
import java.util.List;

//Nombre de la clase
public class Clase {

    // 1.Atributos
    private final String nombre;
    private final DayOfWeek dia; // Enum de java.time: MONDAY, TUESDAY…
    private final int plazas;
    private final List<Socio> inscritos = new ArrayList<>();
    private final Deque<Socio> espera = new ArrayDeque<>(); // Cola FIFO: el primero que llega, el primero que entra

    // 2.Constructor
    public Clase(String nombre, DayOfWeek dia, int plazas) {
        // Comprobamos las plazas
        if (plazas <= 0) {
            throw new IllegalArgumentException("Una clase necesita al menos una plaza");
        }
        this.nombre = nombre;
        this.dia = dia;
        this.plazas = plazas;
    }

    // 3.Getters
    public String getNombre() { return nombre; }
    public DayOfWeek getDia() { return dia; }
    public int getPlazas() { return plazas; }

    // 4.Métodos
    // Comprobamos si está apuntado, con plaza o esperando
    public boolean estaApuntado(Socio s) {
        return inscritos.contains(s) || espera.contains(s);
    }

    // Comprobamos si tiene plaza
    public boolean tieneInscrito(Socio s) {
        return inscritos.contains(s);
    }

    // MÉTODO PARA APUNTAR
    // Devolvemos true si entra en la clase y false si queda en la lista de espera
    boolean apuntar(Socio s) {
        if (inscritos.size() < plazas) {
            inscritos.add(s);
            return true;
        }
        espera.addLast(s); // No hay sitio: lo ponemos al final de la cola
        return false;
    }

    // MÉTODO PARA DESAPUNTAR
    // Devolvemos el socio que pasa de la espera a la clase, o null si no había nadie esperando
    Socio desapuntar(Socio s) {
        if (espera.remove(s)) {
            return null; // Estaba esperando: solo sale de la cola
        }
        if (!inscritos.remove(s)) {
            throw new IllegalArgumentException(s + " no está en " + nombre);
        }
        // Buscamos al primero de la espera que esté al corriente de pago: los que deben recibos siguen esperando
        Socio entra = null;
        for (Socio e : espera) {
            if (e.isAlCorriente()) {
                entra = e;
                break;
            }
        }
        if (entra != null) {
            espera.remove(entra);
            inscritos.add(entra); // Ocupa la plaza libre
        }
        return entra;
    }

    // Calculamos el porcentaje de plazas ocupadas
    public double ocupacion() {
        return 100.0 * inscritos.size() / plazas;
    }

    // Devolvemos copias o vistas de solo lectura de las listas
    public List<Socio> getInscritos() { return Collections.unmodifiableList(inscritos); }
    public List<Socio> getEspera() { return new ArrayList<>(espera); }
}
