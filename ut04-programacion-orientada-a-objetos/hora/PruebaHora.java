//Autor: JAPR
//Fecha: 29/Nov/2026
//Programa PruebaHora.java

package hora;

public class PruebaHora {
    public static void main(String[] args) {
        Hora h = new Hora(23, 59, 58);
        System.out.println("Inicio:            " + h);
        h.tic();
        System.out.println("Tras un tic:       " + h); // 23:59:59
        h.tic();
        System.out.println("Cambio de día:     " + h); // 00:00:00

        h.sumarSegundos(-1);
        System.out.println("Restar 1 segundo:  " + h); // 23:59:59 (floorMod con negativos)
        h.sumarSegundos(2 * 86400 + 3661); // Dos días más 1 h 1 min 1 s
        System.out.println("Sumar 2 días y 1:01:01: " + h); // 01:01:00

        Hora entrada = new Hora(8, 30, 0);
        Hora salida = new Hora(15, 15, 30);
        int d = salida.diferencia(entrada);
        System.out.printf("%nDe %s a %s: %d s (%s)%n", entrada, salida, d, new Hora(d)); // La diferencia como hora
        System.out.println("¿Entrada antes que salida? " + entrada.esAntesDe(salida));

        System.out.println("\n--- Formato 12 h ---");
        int[][] casos = {{0, 0, 0}, {12, 0, 0}, {13, 5, 0}, {23, 59, 59}};
        for (int[] c : casos) {
            Hora x = new Hora(c[0], c[1], c[2]);
            System.out.println(x + " -> " + x.aFormato12());
        }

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
