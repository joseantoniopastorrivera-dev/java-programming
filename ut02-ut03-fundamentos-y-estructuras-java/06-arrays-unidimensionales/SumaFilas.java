//Autor: JAPR
//Fecha: 15/Dic/2026
//Realiza un programa que sume cada fila de una matriz y devuelva las sumas en un array.

//Importamos las clases que necesitamos
import java.util.Arrays;

//Nombre de la clase
public class SumaFilas {

    // Método que suma las filas
    static int[] sumaFilas(int[][] m) {
        int[] r = new int[m.length]; // Una suma por cada fila
        for (int i = 0; i < m.length; i++) {
            for (int j = 0; j < m[i].length; j++) {
                r[i] += m[i][j];
            }
        }
        return r;
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Declaramos los casos de prueba y lo que esperamos
        int[][][] casos = {{{1, 2, 3}, {4, 5, 6}}, {{7}}, {{1, -1}, {0, 0}, {2, 2}}};
        int[][] esperado = {{6, 15}, {7}, {0, 0, 4}};
        int fallos = 0;

        // Recorremos los casos y comparamos
        System.out.println("---SUMA DE FILAS---");
        for (int i = 0; i < casos.length; i++) {
            int[] r = sumaFilas(casos[i]);
            System.out.println(Arrays.deepToString(casos[i]) + " -> " + Arrays.toString(r));
            if (!Arrays.equals(r, esperado[i])) fallos++;
        }

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
