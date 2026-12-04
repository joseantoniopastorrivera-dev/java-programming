//Autor: JAPR
//Fecha: 29/Nov/2026
//Clase Hora.java
//Hora del día (HH:MM:SS) que valida sus datos y suma tiempo pasando de un día al siguiente.

//Carpeta a la que pertenece
package hora;

//Nombre de la clase
public class Hora {

    // 1.Atributos
    private static final int SEGUNDOS_DIA = 24 * 60 * 60; // Constante con los segundos de un día: 86400

    // Guardamos un único número con los segundos: así sumar y comparar es una simple operación con enteros
    private int segundos;

    // 2.Constructores
    // Sin parámetros: empezamos a medianoche
    public Hora() {
        this(0); // Llamamos al constructor de los segundos con 0
    }

    // Con horas, minutos y segundos
    public Hora(int horas, int minutos, int segs) {
        // Comprobamos que cada valor está dentro de su rango
        if (horas < 0 || horas > 23 || minutos < 0 || minutos > 59 || segs < 0 || segs > 59) {
            throw new IllegalArgumentException(String.format("Hora no válida: %d:%d:%d", horas, minutos, segs));
        }
        // Lo pasamos todo a segundos
        this.segundos = horas * 3600 + minutos * 60 + segs;
    }

    // Con los segundos desde medianoche
    public Hora(int segundosDesdeMedianoche) {
        // Comprobamos que no se sale del día
        if (segundosDesdeMedianoche < 0 || segundosDesdeMedianoche >= SEGUNDOS_DIA) {
            throw new IllegalArgumentException("Segundos fuera del día: " + segundosDesdeMedianoche);
        }
        this.segundos = segundosDesdeMedianoche;
    }

    // 3.Getters (los calculamos a partir del total de segundos)
    public int getHoras() { return segundos / 3600; }          // División entera: nos quedamos con las horas
    public int getMinutos() { return segundos % 3600 / 60; }   // Lo que sobra de las horas, pasado a minutos
    public int getSegundos() { return segundos % 60; }

    // 4.Métodos
    // Sumamos un segundo
    public void tic() {
        sumarSegundos(1);
    }

    // MÉTODO PARA SUMAR SEGUNDOS (admite negativos y varios días)
    // Usamos Math.floorMod en vez de %: con negativos, -1 % 86400 da -1, pero floorMod da 86399
    public void sumarSegundos(int cantidad) {
        segundos = (int) Math.floorMod((long) segundos + cantidad, SEGUNDOS_DIA); // long: la suma no desborda int
    }

    // Devolvemos los segundos que han pasado desde medianoche
    public int segundosDesdeMedianoche() {
        return segundos;
    }

    // Calculamos la diferencia en segundos con otra hora (siempre positiva)
    public int diferencia(Hora otra) {
        return Math.abs(segundos - otra.segundos);
    }

    // Comprobamos si esta hora va antes que la otra
    public boolean esAntesDe(Hora otra) {
        return segundos < otra.segundos;
    }

    // MÉTODO DEL FORMATO DE 12 HORAS
    // 0 h → 12 AM, 12 h → 12 PM, 13 h → 01 PM
    public String aFormato12() {
        int h = getHoras();
        String sufijo = h < 12 ? "AM" : "PM"; // Antes de las 12 es AM, a partir de las 12 es PM
        int h12 = h % 12 == 0 ? 12 : h % 12;  // Las 0 y las 12 se escriben como 12
        return String.format("%02d:%02d:%02d %s", h12, getMinutos(), getSegundos(), sufijo);
    }

    // 5.toString
    // Sobreescribimos el método original de Java. %02d: entero con 2 cifras rellenando con ceros (5 → 05)
    @Override
    public String toString() {
        return String.format("%02d:%02d:%02d", getHoras(), getMinutos(), getSegundos());
    }
}
