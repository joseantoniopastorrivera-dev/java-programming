//Autor: JAPR
//Fecha: 01/Dic/2026
//Lógica Cronometro.java (sin Swing)

package cronometro;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.function.LongSupplier;

public class Cronometro {
    private final LongSupplier reloj;  // Función que da la hora actual en ms (inyectada desde fuera)
    private long acumulado = 0;        // Tiempo de los tramos ya terminados
    private long inicioTramo = 0;      // Cuándo empezó el tramo actual
    private boolean enMarcha = false;
    private final List<Long> vueltas = new ArrayList<>();

    // El reloj se recibe como parámetro: en el programa real es System::currentTimeMillis
    // y en las pruebas uno falso que se adelanta a mano (así las pruebas no esperan)
    public Cronometro(LongSupplier reloj) {
        this.reloj = reloj;
    }

    public void iniciar() {
        if (!enMarcha) {
            inicioTramo = reloj.getAsLong();
            enMarcha = true;
        }
    }

    public void pausar() {
        if (enMarcha) {
            acumulado += reloj.getAsLong() - inicioTramo; // Se guarda lo que ha durado este tramo
            enMarcha = false;
        }
    }

    public void reiniciar() {
        acumulado = 0;
        enMarcha = false;
        vueltas.clear();
    }

    // Tiempo total: lo acumulado más, si está en marcha, lo que lleva el tramo actual
    public long tiempoMs() {
        return acumulado + (enMarcha ? reloj.getAsLong() - inicioTramo : 0);
    }

    public long vuelta() {
        if (!enMarcha) {
            throw new IllegalStateException("Solo se marcan vueltas con el cronómetro en marcha");
        }
        long t = tiempoMs();
        vueltas.add(t);
        return t;
    }

    public boolean isEnMarcha() { return enMarcha; }

    public List<Long> getVueltas() {
        return Collections.unmodifiableList(vueltas);
    }

    // mm:ss.cc. 61.234 ms → 01:01.23
    public static String formatear(long ms) {
        long minutos = ms / 60000;
        long segundos = (ms / 1000) % 60;
        long centesimas = (ms / 10) % 100;
        return String.format("%02d:%02d.%02d", minutos, segundos, centesimas);
    }
}
