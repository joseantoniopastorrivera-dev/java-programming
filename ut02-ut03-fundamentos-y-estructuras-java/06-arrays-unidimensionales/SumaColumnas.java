//Autor: JAPR
//Fecha: 15/Dic/2026
//Realiza un programa que sume cada columna de una matriz y devuelva las sumas en un array.

//Importamos las clases que necesitamos
import java.util.Arrays;

//Nombre de la clase
public class SumaColumnas {

    // Método que suma las columnas
    static int[] sumaColumnas(int[][] m) {
        int[] r = new int[m[0].length]; // Una suma por cada columna
        for (int j = 0; j < m[0].length; j++) {
            for (int i = 0; i < m.length; i++) { // Ahora el bucle de fuera recorre columnas
                r[j] += m[i][j];
            }
        }
        return r;
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Declaramos los casos de prueba y lo que esperamos
        int[][][] casos = {{{1, 2, 3}, {4, 5, 6}}, {{7}}, {{1}, {2}, {3}}};
        int[][] esperado = {{5, 7, 9}, {7}, {6}};
        int fallos = 0;

        // Recorremos los casos y comparamos
        System.out.println("---SUMA DE COLUMNAS---");
        for (int i = 0; i < casos.length; i++) {
            int[] r = sumaColumnas(casos[i]);
            System.out.println(Arrays.deepToString(casos[i]) + " -> " + Arrays.toString(r));
            if (!Arrays.equals(r, esperado[i])) fallos++;
        }

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
