//Autor: JAPR
//Fecha: 01/Dic/2026
//Clase Cronometro.java
//Lógica del cronómetro (sin Swing): iniciar, pausar, reiniciar y marcar vueltas, con un reloj que se inyecta.

//Carpeta a la que pertenece
package cronometro;

//Importamos las clases que necesitamos
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.function.LongSupplier;

//Nombre de la clase
public class Cronometro {

    // 1.Atributos
    private final LongSupplier reloj;  // Función que da la hora actual en ms (nos la pasan desde fuera)
    private long acumulado = 0;        // Tiempo de los tramos ya terminados
    private long inicioTramo = 0;      // Cuándo empezó el tramo actual
    private boolean enMarcha = false;
    private final List<Long> vueltas = new ArrayList<>();

    // 2.Constructor
    // Recibimos el reloj como parámetro: en el programa real es System::currentTimeMillis
    // y en las pruebas uno falso que adelantamos a mano (así las pruebas no esperan)
    public Cronometro(LongSupplier reloj) {
        this.reloj = reloj;
    }

    // 3.Métodos
    // Iniciamos, si no estaba ya en marcha
    public void iniciar() {
        if (!enMarcha) {
            inicioTramo = reloj.getAsLong();
            enMarcha = true;
        }
    }

    // Pausamos, si estaba en marcha
    public void pausar() {
        if (enMarcha) {
            acumulado += reloj.getAsLong() - inicioTramo; // Guardamos lo que ha durado este tramo
            enMarcha = false;
        }
    }

    // Volvemos a cero y borramos las vueltas
    public void reiniciar() {
        acumulado = 0;
        enMarcha = false;
        vueltas.clear();
    }

    // Tiempo total: lo acumulado más, si está en marcha, lo que lleva el tramo actual
    public long tiempoMs() {
        return acumulado + (enMarcha ? reloj.getAsLong() - inicioTramo : 0);
    }

    // Marcamos una vuelta
    public long vuelta() {
        if (!enMarcha) {
            throw new IllegalStateException("Solo se marcan vueltas con el cronómetro en marcha");
        }
        long t = tiempoMs();
        vueltas.add(t);
        return t;
    }

    // 4.Getters
    public boolean isEnMarcha() { return enMarcha; }

    public List<Long> getVueltas() {
        return Collections.unmodifiableList(vueltas);
    }

    // MÉTODO PARA FORMATEAR
    // Pasamos los milisegundos a mm:ss.cc. Por ejemplo, 61.234 ms → 01:01.23
    public static String formatear(long ms) {
        long minutos = ms / 60000;
        long segundos = (ms / 1000) % 60;
        long centesimas = (ms / 10) % 100;
        return String.format("%02d:%02d.%02d", minutos, segundos, centesimas);
    }
}
