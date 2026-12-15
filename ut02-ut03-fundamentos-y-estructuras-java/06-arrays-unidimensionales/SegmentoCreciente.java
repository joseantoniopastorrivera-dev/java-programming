//Autor: JAPR
//Fecha: 15/Dic/2026
//Realiza un programa que calcule la longitud del tramo seguido más largo en el que cada valor
//es mayor que el anterior. Por ejemplo, en {1, 2, 3, 1, 2} el tramo más largo mide 3.

//Importamos las clases que necesitamos
import java.util.Arrays;

//Nombre de la clase
public class SegmentoCreciente {

    // Método que mide el tramo creciente más largo
    static int tramoMasLargo(int[] a) {
        if (a.length == 0) return 0;
        int mejor = 1;
        int actual = 1;
        for (int i = 1; i < a.length; i++) {
            if (a[i] > a[i - 1]) actual++;
            else actual = 1; // Se rompe el tramo y empezamos a contar de nuevo
            if (actual > mejor) mejor = actual;
        }
        return mejor;
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Declaramos los casos de prueba y lo que esperamos
        int[][] casos = {{1, 2, 3, 1, 2}, {5, 4, 3}, {}, {1, 2, 2, 3, 4, 5}};
        int[] esperado = {3, 1, 0, 4};
        int fallos = 0;

        // Recorremos los casos y comparamos
        System.out.println("---TRAMO CRECIENTE MÁS LARGO---");
        for (int i = 0; i < casos.length; i++) {
            int r = tramoMasLargo(casos[i]);
            System.out.println(Arrays.toString(casos[i]) + " -> " + r);
            if (r != esperado[i]) fallos++;
        }

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
