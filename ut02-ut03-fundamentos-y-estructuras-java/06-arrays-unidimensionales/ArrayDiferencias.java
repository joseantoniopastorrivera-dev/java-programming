//Autor: JAPR
//Fecha: 15/Dic/2026
//Realiza un programa que construya el array de diferencias: cada posición guarda el siguiente
//valor menos el actual. Por ejemplo, {1, 4, 9, 16} da {3, 5, 7}.

//Importamos las clases que necesitamos
import java.util.Arrays;

//Nombre de la clase
public class ArrayDiferencias {

    // Método que calcula las diferencias
    static int[] diferencias(int[] a) {
        int[] r = new int[Math.max(0, a.length - 1)]; // Hay una diferencia menos que valores
        for (int i = 0; i < r.length; i++) {
            r[i] = a[i + 1] - a[i];
        }
        return r;
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Declaramos los casos de prueba y lo que esperamos
        int[][] casos = {{1, 4, 9, 16}, {5}, {3, 1}};
        int[][] esperado = {{3, 5, 7}, {}, {-2}};
        int fallos = 0;

        // Recorremos los casos y comparamos
        System.out.println("---ARRAY DE DIFERENCIAS---");
        for (int i = 0; i < casos.length; i++) {
            int[] r = diferencias(casos[i]);
            System.out.println(Arrays.toString(casos[i]) + " -> " + Arrays.toString(r));
            if (!Arrays.equals(r, esperado[i])) fallos++;
        }

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
