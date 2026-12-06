//Autor: JAPR
//Fecha: 06/Dic/2026
//Escribe un programa que calcule la traspuesta de una matriz (las filas pasan a ser columnas)
//y que diga si una matriz cuadrada es simétrica (igual a su traspuesta).
//Ejemplo: {{1,2,3},{4,5,6}} -> {{1,4},{2,5},{3,6}}.

//Importamos las clases que necesitamos
import java.util.Arrays;

//Nombre de la clase
public class MatrizTraspuesta {

    // MÉTODO QUE DEVUELVE LA TRASPUESTA
    static int[][] traspuesta(int[][] m) {
        if (m.length == 0) {
            return new int[0][0];
        }
        int filas = m.length;
        int columnas = m[0].length;
        // La traspuesta tiene las dimensiones al revés
        int[][] t = new int[columnas][filas];
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                t[j][i] = m[i][j]; // El elemento (i, j) pasa a la posición (j, i)
            }
        }
        return t;
    }

    // MÉTODO QUE DICE SI ES SIMÉTRICA
    static boolean esSimetrica(int[][] m) {
        for (int i = 0; i < m.length; i++) {
            if (m[i].length != m.length) {
                return false; // Solo las cuadradas pueden ser simétricas
            }
            // Basta con mirar el triángulo de arriba: j empieza después de la diagonal
            for (int j = i + 1; j < m.length; j++) {
                if (m[i][j] != m[j][i]) {
                    return false;
                }
            }
        }
        return true;
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {
        int fallos = 0;

        // Traspuesta de una matriz rectangular
        int[][] a = {{1, 2, 3}, {4, 5, 6}};
        int[][] ta = traspuesta(a);
        System.out.println("---TRASPUESTA---");
        System.out.println(Arrays.deepToString(a) + " -> " + Arrays.deepToString(ta));
        // deepEquals compara arrays de arrays elemento a elemento
        if (!Arrays.deepEquals(ta, new int[][]{{1, 4}, {2, 5}, {3, 6}})) fallos++;
        // La traspuesta de la traspuesta es la original
        if (!Arrays.deepEquals(traspuesta(ta), a)) fallos++;

        // Simetría
        int[][] simetrica = {{1, 7, 3}, {7, 4, 5}, {3, 5, 6}};
        int[][] noSimetrica = {{1, 2}, {3, 1}};
        System.out.println("\n---SIMETRÍA---");
        System.out.println(Arrays.deepToString(simetrica) + " -> " + esSimetrica(simetrica));
        System.out.println(Arrays.deepToString(noSimetrica) + " -> " + esSimetrica(noSimetrica));
        if (!esSimetrica(simetrica)) fallos++;
        if (esSimetrica(noSimetrica)) fallos++;
        if (esSimetrica(a)) fallos++; // No es cuadrada

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
