//Autor: JAPR
//Fecha: 15/Dic/2026
//Realiza un programa que encuentre el mínimo y el máximo de un array recorriéndolo una sola vez.
//Devuelve los dos en un array de dos posiciones: {mínimo, máximo}.

//Importamos las clases que necesitamos
import java.util.Arrays;

//Nombre de la clase
public class MaximoMinimo {

    // Método que busca el mínimo y el máximo
    static int[] minMax(int[] a) {
        int min = a[0]; // Empezamos con el primero y no con 0, por si todos son negativos
        int max = a[0];
        for (int i = 1; i < a.length; i++) {
            if (a[i] < min) min = a[i];
            if (a[i] > max) max = a[i];
        }
        return new int[] {min, max};
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Declaramos los casos de prueba y lo que esperamos
        int[][] casos = {{3, 9, -2, 7}, {5}, {-1, -8, -3}};
        int[][] esperado = {{-2, 9}, {5, 5}, {-8, -1}};
        int fallos = 0;

        // Recorremos los casos y comparamos
        System.out.println("---MÁXIMO Y MÍNIMO---");
        for (int i = 0; i < casos.length; i++) {
            int[] r = minMax(casos[i]);
            System.out.println(Arrays.toString(casos[i]) + " -> mínimo " + r[0] + ", máximo " + r[1]);
            if (!Arrays.equals(r, esperado[i])) fallos++;
        }

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
