//Autor: JAPR
//Fecha: 30/Nov/2026
//Clase Semaforo.java
//Semáforo que avanza en el tiempo, tiene botón de peatón, puede averiarse y guarda un historial de cambios.

//Carpeta a la que pertenece
package semaforo;

//Importamos las clases que necesitamos
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

//Nombre de la clase
public class Semaforo {

    // 1.Atributos
    private static final int VERDE_PEATON = 10; // Lo que queda de verde al pulsar el botón

    private final String nombre;
    private EstadoSemaforo estado = EstadoSemaforo.ROJO;
    private int restante = EstadoSemaforo.ROJO.getDuracion(); // Segundos que le quedan al estado actual
    private int reloj = 0;                                     // Segundos totales desde que se creó
    private final List<String> historial = new ArrayList<>();

    // 2.Constructor
    public Semaforo(String nombre) {
        this.nombre = nombre;
        historial.add("0 s: " + estado); // Apuntamos el estado inicial
    }

    // 3.Getters
    public EstadoSemaforo getEstado() { return estado; }
    public int getRestante() { return restante; }

    // 4.Métodos
    // Método privado que cambia de estado y lo apunta en el historial
    private void cambiarA(EstadoSemaforo nuevo) {
        estado = nuevo;
        restante = nuevo.getDuracion();
        historial.add(reloj + " s: " + nuevo);
    }

    // MÉTODO PARA AVANZAR
    // Avanzamos segundo a segundo: así un salto grande pasa por todos los cambios intermedios
    public void avanzar(int segundos) {
        if (segundos < 0) {
            throw new IllegalArgumentException("El tiempo no va hacia atrás");
        }
        for (int i = 0; i < segundos; i++) {
            reloj++;
            if (estado == EstadoSemaforo.INTERMITENTE) {
                continue; // En avería no cambia de estado
            }
            restante--;
            if (restante == 0) {
                cambiarA(estado.siguiente());
            }
        }
    }

    // Ponemos el semáforo en avería
    public void averia() {
        cambiarA(EstadoSemaforo.INTERMITENTE);
    }

    // Lo reparamos, solo si estaba averiado
    public void reparar() {
        if (estado != EstadoSemaforo.INTERMITENTE) {
            throw new IllegalStateException(nombre + " no está averiado");
        }
        cambiarA(EstadoSemaforo.ROJO);
    }

    // MÉTODO DEL BOTÓN DE PEATÓN
    // Devolvemos true si el botón ha tenido efecto
    public boolean pulsarBotonPeaton() {
        if (estado == EstadoSemaforo.VERDE && restante > VERDE_PEATON) {
            restante = VERDE_PEATON;
            historial.add(reloj + " s: botón de peatón (verde recortado a " + VERDE_PEATON + " s)");
            return true;
        }
        return false;
    }

    // Devolvemos el historial sin dejar que lo modifiquen desde fuera
    public List<String> getHistorial() {
        return Collections.unmodifiableList(historial);
    }

    // 5.toString
    @Override
    public String toString() {
        return nombre + ": " + estado + (estado == EstadoSemaforo.INTERMITENTE ? "" : " (quedan " + restante + " s)");
    }
}
