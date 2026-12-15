//Autor: JAPR
//Fecha: 15/Dic/2026
//Realiza un programa que sume dos matrices del mismo tamaño posición a posición.

//Importamos las clases que necesitamos
import java.util.Arrays;

//Nombre de la clase
public class SumaMatrices {

    // Método que suma dos matrices
    static int[][] sumar(int[][] a, int[][] b) {
        int[][] r = new int[a.length][a[0].length];
        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < a[0].length; j++) {
                r[i][j] = a[i][j] + b[i][j];
            }
        }
        return r;
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Declaramos los casos de prueba y lo que esperamos
        int[][][] as = {{{1, 2}, {3, 4}}, {{1, 2, 3}}};
        int[][][] bs = {{{5, 6}, {7, 8}}, {{-1, 0, 1}}};
        int[][][] esperado = {{{6, 8}, {10, 12}}, {{0, 2, 4}}};
        int fallos = 0;

        // Recorremos los casos y comparamos
        System.out.println("---SUMA DE MATRICES---");
        for (int i = 0; i < as.length; i++) {
            int[][] r = sumar(as[i], bs[i]);
            System.out.println(Arrays.deepToString(r)); // deepToString muestra también los arrays de dentro
            if (!Arrays.deepEquals(r, esperado[i])) fallos++;
        }

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
