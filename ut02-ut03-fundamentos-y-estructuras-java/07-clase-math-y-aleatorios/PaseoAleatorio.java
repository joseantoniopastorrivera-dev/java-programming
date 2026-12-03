//Autor: JAPR
//Fecha: 03/Dic/2026
//Simula el paseo aleatorio de un borracho por una calle de 21 casillas (de 0 a 20). Empieza en la casilla 10
//y en cada paso avanza o retrocede una casilla con la misma probabilidad. El paseo termina al llegar a su
//casa (casilla 20) o al río (casilla 0). Dibuja cada paso con un "*" en su posición.
//Después repite 10.000 paseos (semilla 2026) y muestra el porcentaje que llega a casa y la media de pasos.
//La teoría dice que debería ser un 50 % y unos 100 pasos de media (10 · 10).

//Importamos las clases que necesitamos
import java.util.Random;

//Nombre de la clase
public class PaseoAleatorio {

    // MÉTODO QUE HACE UN PASEO; devuelve los pasos (positivo si llega a casa, negativo si al río)
    static int paseo(Random rnd, boolean dibujar) {
        int pos = 10;
        int pasos = 0;
        while (pos > 0 && pos < 20) {
            pos += rnd.nextBoolean() ? 1 : -1; // nextBoolean es como lanzar una moneda
            pasos++;
            if (dibujar) {
                // Dibujamos la calle con el borracho en su posición
                StringBuilder calle = new StringBuilder("|");
                for (int i = 0; i <= 20; i++) {
                    calle.append(i == pos ? '*' : '.');
                }
                System.out.println(calle.append("|"));
            }
        }
        return pos == 20 ? pasos : -pasos;
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Dibujamos un paseo de ejemplo
        Random rnd = new Random(2026);
        System.out.println("---UN PASEO---  (río a la izquierda, casa a la derecha)");
        int r = paseo(rnd, true);
        System.out.println(r > 0 ? "Llega a casa en " + r + " pasos" : "Cae al río en " + (-r) + " pasos");

        // Repetimos muchos paseos para sacar estadísticas
        int total = 10000;
        int aCasa = 0;
        long sumaPasos = 0;
        for (int i = 0; i < total; i++) {
            int p = paseo(rnd, false);
            if (p > 0) {
                aCasa++;
            }
            sumaPasos += Math.abs(p);
        }
        double porcentaje = aCasa * 100.0 / total;
        double media = (double) sumaPasos / total;
        System.out.println("\n---ESTADÍSTICAS DE " + total + " PASEOS---");
        System.out.printf("Llegan a casa: %.1f %%%n", porcentaje);
        System.out.printf("Pasos de media: %.1f%n", media);

        // Veredicto final: comprobamos que se parece a la teoría
        boolean ok = Math.abs(porcentaje - 50) < 3 && Math.abs(media - 100) < 10;
        System.out.println(ok ? "Todas las pruebas correctas" : "Hay fallos");
    }
}
