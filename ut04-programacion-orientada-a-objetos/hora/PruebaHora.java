//Autor: JAPR
//Fecha: 29/Nov/2026
//Clase PruebaHora.java
//Prueba la clase Hora: cambios de minuto, hora y día, diferencias, formato de 12 horas y errores.

//Carpeta a la que pertenece
package hora;

//Nombre de la clase
public class PruebaHora {

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Creamos la hora y probamos el tic
        Hora h = new Hora(23, 59, 58);
        System.out.println("Inicio:            " + h);
        h.tic();
        System.out.println("Tras un tic:       " + h); // Debería dar 23:59:59
        h.tic();
        System.out.println("Cambio de día:     " + h); // Debería dar 00:00:00

        // Probamos a sumar y restar segundos
        h.sumarSegundos(-1);
        System.out.println("Restar 1 segundo:  " + h); // 23:59:59 (gracias a floorMod con negativos)
        h.sumarSegundos(2 * 86400 + 3661); // Dos días más 1 h 1 min 1 s
        System.out.println("Sumar 2 días y 1:01:01: " + h); // Debería dar 01:01:00

        // Probamos la diferencia entre dos horas
        Hora entrada = new Hora(8, 30, 0);
        Hora salida = new Hora(15, 15, 30);
        int d = salida.diferencia(entrada);
        System.out.printf("%nDe %s a %s: %d s (%s)%n", entrada, salida, d, new Hora(d)); // Mostramos la diferencia también como hora
        System.out.println("¿Entrada antes que salida? " + entrada.esAntesDe(salida));

        // Probamos el formato de 12 horas
        System.out.println("\n--- Formato 12 h ---");
        int[][] casos = {{0, 0, 0}, {12, 0, 0}, {13, 5, 0}, {23, 59, 59}};
        for (int[] c : casos) {
            Hora x = new Hora(c[0], c[1], c[2]);
            System.out.println(x + " -> " + x.aFormato12());
        }

        // Probamos los errores
        System.out.println("\n--- Errores ---");
        try {
            new Hora(24, 0, 0);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
        try {
            new Hora(90000);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
