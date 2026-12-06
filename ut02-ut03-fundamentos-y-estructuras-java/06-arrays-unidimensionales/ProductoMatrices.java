//Autor: JAPR
//Fecha: 06/Dic/2026
//Escribe un programa que multiplique dos matrices. Solo se puede si las columnas de la primera
//coinciden con las filas de la segunda; si no, el método devuelve null.
//Ejemplo: una 2x3 por una 3x2 da una 2x2.

//Importamos las clases que necesitamos
import java.util.Arrays;

//Nombre de la clase
public class ProductoMatrices {

    // MÉTODO QUE MULTIPLICA a (n x m) POR b (m x p)
    static int[][] multiplicar(int[][] a, int[][] b) {
        if (a.length == 0 || b.length == 0 || a[0].length != b.length) {
            return null; // Dimensiones incompatibles
        }
        int n = a.length;
        int m = b.length;
        int p = b[0].length;
        int[][] c = new int[n][p];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < p; j++) {
                // c[i][j] es la fila i de a "por" la columna j de b
                int suma = 0;
                for (int k = 0; k < m; k++) {
                    suma += a[i][k] * b[k][j];
                }
                c[i][j] = suma;
            }
        }
        return c;
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {
        int fallos = 0;

        int[][] a = {{1, 2, 3}, {4, 5, 6}};
        int[][] b = {{7, 8}, {9, 10}, {11, 12}};
        int[][] c = multiplicar(a, b);
        System.out.println("---PRODUCTO DE MATRICES---");
        System.out.println(Arrays.deepToString(a) + " x " + Arrays.deepToString(b) + " = " + Arrays.deepToString(c));
        // 1*7+2*9+3*11 = 58, 1*8+2*10+3*12 = 64...
        if (!Arrays.deepEquals(c, new int[][]{{58, 64}, {139, 154}})) fallos++;

        // Por la identidad se queda igual
        int[][] id = {{1, 0}, {0, 1}};
        int[][] x = {{3, -2}, {5, 4}};
        if (!Arrays.deepEquals(multiplicar(x, id), x)) fallos++;

        // El producto no es conmutativo
        int[][] p = {{1, 1}, {0, 1}};
        int[][] q = {{1, 0}, {1, 1}};
        System.out.println("PxQ = " + Arrays.deepToString(multiplicar(p, q)) + ", QxP = " + Arrays.deepToString(multiplicar(q, p)));
        if (Arrays.deepEquals(multiplicar(p, q), multiplicar(q, p))) fallos++;

        // Dimensiones que no encajan: 2x3 por 2x3
        if (multiplicar(a, a) != null) fallos++;

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
