//Autor: JAPR
//Fecha: 29/Nov/2026
//Clase Hora.java

package hora;

public class Hora {
    private static final int SEGUNDOS_DIA = 24 * 60 * 60; // 86400

    // Se guarda un único número: así sumar y comparar es una simple operación con enteros
    private int segundos;

    public Hora() {
        this(0); // Medianoche
    }

    public Hora(int horas, int minutos, int segs) {
        if (horas < 0 || horas > 23 || minutos < 0 || minutos > 59 || segs < 0 || segs > 59) {
            throw new IllegalArgumentException(String.format("Hora no válida: %d:%d:%d", horas, minutos, segs));
        }
        this.segundos = horas * 3600 + minutos * 60 + segs;
    }

    public Hora(int segundosDesdeMedianoche) {
        if (segundosDesdeMedianoche < 0 || segundosDesdeMedianoche >= SEGUNDOS_DIA) {
            throw new IllegalArgumentException("Segundos fuera del día: " + segundosDesdeMedianoche);
        }
        this.segundos = segundosDesdeMedianoche;
    }

    // Getters calculados a partir del total
    public int getHoras() { return segundos / 3600; }          // División entera
    public int getMinutos() { return segundos % 3600 / 60; }   // Lo que sobra de las horas, en minutos
    public int getSegundos() { return segundos % 60; }

    public void tic() {
        sumarSegundos(1);
    }

    // Math.floorMod en vez de %: con negativos, -1 % 86400 da -1, pero floorMod da 86399
    public void sumarSegundos(int cantidad) {
        segundos = Math.floorMod(segundos + cantidad, SEGUNDOS_DIA);
    }

    public int segundosDesdeMedianoche() {
        return segundos;
    }

    public int diferencia(Hora otra) {
        return Math.abs(segundos - otra.segundos);
    }

    public boolean esAntesDe(Hora otra) {
        return segundos < otra.segundos;
    }

    // 0 h → 12 AM, 12 h → 12 PM, 13 h → 01 PM
    public String aFormato12() {
        int h = getHoras();
        String sufijo = h < 12 ? "AM" : "PM";
        int h12 = h % 12 == 0 ? 12 : h % 12;
        return String.format("%02d:%02d:%02d %s", h12, getMinutos(), getSegundos(), sufijo);
    }

    // %02d: entero con 2 cifras rellenando con ceros (5 → 05)
    @Override
    public String toString() {
        return String.format("%02d:%02d:%02d", getHoras(), getMinutos(), getSegundos());
    }
}
