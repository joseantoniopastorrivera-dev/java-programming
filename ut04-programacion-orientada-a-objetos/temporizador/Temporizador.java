//Autor: JAPR
//Fecha: 06/Dic/2026
//Clase Temporizador.java
//Temporizador de cocina que cuenta hacia atrás en minutos y segundos, se pausa y suena al llegar a cero.

//Carpeta a la que pertenece
package temporizador;

//Nombre de la clase
public class Temporizador {

    // 1.Atributos
    public static final int MAXIMO = 99 * 60 + 59; // 99:59, lo más que cabe en la pantalla
    private int segundosRestantes;
    private boolean enMarcha;
    private boolean sonando;

    // 2.Constructores
    public Temporizador(int minutos, int segundos) {
        // Validamos antes de guardar: un temporizador con tiempo negativo no tiene sentido
        if (minutos < 0 || segundos < 0 || segundos > 59) {
            throw new IllegalArgumentException("Tiempo no válido: " + minutos + ":" + segundos);
        }
        int total = minutos * 60 + segundos;
        if (total > MAXIMO) {
            throw new IllegalArgumentException("Como mucho 99:59");
        }
        this.segundosRestantes = total;
        this.enMarcha = false; // Recién creado está parado
        this.sonando = false;
    }

    // 3.Métodos
    public void arrancar() {
        // Si ya está a cero no tiene nada que contar
        if (segundosRestantes > 0) {
            enMarcha = true;
        }
    }

    public void pausar() {
        enMarcha = false;
    }

    // Simula que pasa un segundo (lo llamaría un reloj externo)
    public void tic() {
        if (!enMarcha) {
            return; // En pausa el tiempo no baja
        }
        segundosRestantes--;
        if (segundosRestantes == 0) {
            enMarcha = false;
            sonando = true;
        }
    }

    // Añade un minuto sin pasarse del máximo (el botón "+1 min" de los microondas)
    public void sumarMinuto() {
        segundosRestantes = Math.min(segundosRestantes + 60, MAXIMO);
        sonando = false;
    }

    public void apagarAlarma() {
        sonando = false;
    }

    // 4.Getters
    public int getSegundosRestantes() {
        return segundosRestantes;
    }

    public boolean isEnMarcha() {
        return enMarcha;
    }

    public boolean isSonando() {
        return sonando;
    }

    // 5.toString con formato mm:ss
    @Override
    public String toString() {
        // %02d rellena con un cero a la izquierda: 5 -> "05"
        return String.format("%02d:%02d%s", segundosRestantes / 60, segundosRestantes % 60,
                sonando ? " ¡RIIING!" : (enMarcha ? " (en marcha)" : " (parado)"));
    }
}
