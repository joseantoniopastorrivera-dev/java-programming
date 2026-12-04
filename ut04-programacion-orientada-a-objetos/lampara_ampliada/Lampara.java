//Autor: JAPR
//Fecha: 28/Nov/2026
//Clase Lampara.java
//Lámpara ampliada: se enciende, se apaga, sube y baja la intensidad, tiene modos y acumula su consumo.

//Carpeta a la que pertenece
package lampara_ampliada;

//Nombre de la clase
public class Lampara {

    // 1.Atributos
    private static final int MIN = 0;   // Ponemos los límites de la intensidad como constantes:
    private static final int MAX = 100; // así no hay "números mágicos" por el código

    private final String nombre;
    private final double potenciaMaxima; // Vatios a intensidad 100
    private boolean encendida;
    private int intensidad;
    private double consumoWh;            // Energía acumulada en vatios-hora

    // 2.Constructor
    public Lampara(String nombre, double potenciaMaxima) {
        this.nombre = nombre;
        this.potenciaMaxima = potenciaMaxima;
        this.encendida = false; // Empieza apagada, como en el ejercicio original
        this.intensidad = MIN;
        this.consumoWh = 0;
    }

    // 3.Métodos
    // Encendemos la lámpara
    public void encender() {
        if (!encendida) {      // Solo si estaba apagada: encender dos veces no cambia nada
            encendida = true;
            intensidad = MAX;
        }
    }

    // Apagamos la lámpara
    public void apagar() {
        encendida = false;
        intensidad = MIN;
    }

    // Cambiamos al estado contrario reutilizando los otros dos métodos
    public void conmutar() {
        if (encendida) {
            apagar();
        } else {
            encender();
        }
    }

    // Subimos la intensidad. Math.min evita pasarse de 100, y si estaba apagada, subir la enciende
    public void subir(int puntos) {
        comprobarPuntos(puntos);
        intensidad = Math.min(MAX, intensidad + puntos);
        encendida = intensidad > MIN;
    }

    // Bajamos la intensidad. Math.max evita bajar de 0, y si llega a 0 se queda apagada
    public void bajar(int puntos) {
        comprobarPuntos(puntos);
        intensidad = Math.max(MIN, intensidad - puntos);
        encendida = intensidad > MIN;
    }

    // Con puntos negativos, subir bajaría de 0 y bajar pasaría de 100: los rechazamos
    private void comprobarPuntos(int puntos) {
        if (puntos < 0) {
            throw new IllegalArgumentException("Los puntos no pueden ser negativos: " + puntos);
        }
    }

    // El modo trae su intensidad; al aplicar un modo encendemos la lámpara
    public void aplicarModo(ModoLuz modo) {
        intensidad = modo.getIntensidad();
        encendida = true;
    }

    // MÉTODO DEL CONSUMO
    // Sumamos lo consumido en ese tiempo. Ponemos 100.0 (double) para no hacer división entera
    public void usar(double horas) {
        if (encendida) {
            consumoWh += potenciaMaxima * (intensidad / 100.0) * horas;
        }
    }

    // 4.Getters
    public boolean isEncendida() { return encendida; }
    public int getIntensidad() { return intensidad; }
    public double getConsumoWh() { return consumoWh; }

    // 5.toString
    @Override
    public String toString() {
        // String.format: %-10s rellena el nombre a 10 caracteres alineado a la izquierda
        return String.format("%-10s Luz: %-3s Intensidad: %3d %% Consumo: %.1f Wh",
                nombre, encendida ? "ON" : "OFF", intensidad, consumoWh); // %% escribe un %
    }
}
