//Autor: JAPR
//Fecha: 06/Dic/2026
//Escribe un programa que gire una matriz cuadrada 90 grados en el sentido de las agujas del reloj,
//sobre la propia matriz: primero se traspone y después se da la vuelta a cada fila.
//Ejemplo: {{1,2},{3,4}} -> {{3,1},{4,2}}. Cuatro giros dejan la matriz como estaba.

//Importamos las clases que necesitamos
import java.util.Arrays;

//Nombre de la clase
public class RotarMatriz90 {

    // MÉTODO QUE GIRA LA MATRIZ SOBRE SÍ MISMA
    static void girar(int[][] m) {
        int n = m.length;
        // 1º Trasponemos: intercambiamos (i, j) con (j, i) solo por encima de la diagonal
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                int aux = m[i][j];
                m[i][j] = m[j][i];
                m[j][i] = aux;
            }
        }
        // 2º Damos la vuelta a cada fila (la primera columna pasa a ser la última)
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n / 2; j++) {
                int aux = m[i][j];
                m[i][j] = m[i][n - 1 - j];
                m[i][n - 1 - j] = aux;
            }
        }
    }

    // MÉTODO QUE COPIA UNA MATRIZ (para comparar con la original al final)
    static int[][] copiar(int[][] m) {
        int[][] c = new int[m.length][];
        for (int i = 0; i < m.length; i++) {
            c[i] = m[i].clone(); // clone() copia una fila; copiar solo m duplicaría las referencias
        }
        return c;
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {
        int fallos = 0;

        int[][] m = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        int[][] original = copiar(m);
        System.out.println("---GIRAR MATRIZ 90º---");
        System.out.println("Original: " + Arrays.deepToString(m));
        girar(m);
        System.out.println("Un giro:  " + Arrays.deepToString(m));
        if (!Arrays.deepEquals(m, new int[][]{{7, 4, 1}, {8, 5, 2}, {9, 6, 3}})) fallos++;

        // Tres giros más: vuelve a ser la original
        girar(m);
        girar(m);
        girar(m);
        System.out.println("Cuatro giros: " + Arrays.deepToString(m));
        if (!Arrays.deepEquals(m, original)) fallos++;

        // Caso 2x2 y caso 1x1
        int[][] dos = {{1, 2}, {3, 4}};
        girar(dos);
        if (!Arrays.deepEquals(dos, new int[][]{{3, 1}, {4, 2}})) fallos++;
        int[][] uno = {{5}};
        girar(uno);
        if (uno[0][0] != 5) fallos++;

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
