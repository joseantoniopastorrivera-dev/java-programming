//Autor: JAPR
//Fecha: 01/Dic/2026
//Realiza un programa que compruebe si un sudoku de 9x9 (0 = casilla vacía) es válido: ningún número del
//1 al 9 se repite en una fila, una columna ni un bloque de 3x3. Debe decir además si está completo y,
//si no es válido, indicar dónde está el primer conflicto.

//Nombre de la clase
public class ValidadorSudoku {

    // MÉTODO PARA BUSCAR EL PRIMER CONFLICTO
    // Devuelve null si es válido, o un texto con el primer conflicto
    static String primerConflicto(int[][] s) {
        // Primero comprobamos los valores: si hubiera un 15, usarlo como índice de los arrays de abajo daría error
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                if (s[i][j] < 0 || s[i][j] > 9) {
                    return "valor " + s[i][j] + " no válido en la fila " + (i + 1) + ", columna " + (j + 1);
                }
            }
        }
        // Recorremos a la vez la fila i, la columna i y el bloque i
        for (int i = 0; i < 9; i++) {
            // Usamos un array de 10 booleanos por grupo: vistos[n] dice si el número n ya apareció
            boolean[] fila = new boolean[10];
            boolean[] col = new boolean[10];
            boolean[] bloque = new boolean[10];
            for (int j = 0; j < 9; j++) {
                int nf = s[i][j]; // Casilla j de la fila i
                int nc = s[j][i]; // Casilla j de la columna i (intercambiamos los índices)
                // El bloque i empieza en la fila (i/3)*3 y la columna (i%3)*3; j recorre sus 9 casillas
                int bf = (i / 3) * 3 + j / 3;
                int bc = (i % 3) * 3 + j % 3;
                int nb = s[bf][bc];
                // Comprobamos si alguno ya había aparecido
                if (nf != 0 && fila[nf]) return "el " + nf + " se repite en la fila " + (i + 1);
                if (nc != 0 && col[nc]) return "el " + nc + " se repite en la columna " + (i + 1);
                if (nb != 0 && bloque[nb]) return "el " + nb + " se repite en el bloque " + (i + 1);
                // Los marcamos como vistos. El 0 no lo marcamos porque puede haber muchas casillas vacías
                if (nf != 0) fila[nf] = true;
                if (nc != 0) col[nc] = true;
                if (nb != 0) bloque[nb] = true;
            }
        }
        return null;
    }

    // Método que comprueba si no queda ninguna casilla vacía
    static boolean completo(int[][] s) {
        for (int[] fila : s) {
            for (int n : fila) {
                if (n == 0) return false;
            }
        }
        return true;
    }

    // Método que prueba un sudoku y muestra el resultado por pantalla
    static void probar(String nombre, int[][] s) {
        String error = primerConflicto(s);
        System.out.printf("%-22s -> %s%n", nombre,
                error != null ? "NO válido: " + error : (completo(s) ? "válido y completo" : "válido, sin terminar"));
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Probamos un sudoku resuelto
        int[][] resuelto = {
            {5, 3, 4, 6, 7, 8, 9, 1, 2},
            {6, 7, 2, 1, 9, 5, 3, 4, 8},
            {1, 9, 8, 3, 4, 2, 5, 6, 7},
            {8, 5, 9, 7, 6, 1, 4, 2, 3},
            {4, 2, 6, 8, 5, 3, 7, 9, 1},
            {7, 1, 3, 9, 2, 4, 8, 5, 6},
            {9, 6, 1, 5, 3, 7, 2, 8, 4},
            {2, 8, 7, 4, 1, 9, 6, 3, 5},
            {3, 4, 5, 2, 8, 6, 1, 7, 9},
        };
        probar("Resuelto", resuelto);

        // Hacemos una copia y le quitamos dos números
        int[][] aMedias = new int[9][];
        for (int i = 0; i < 9; i++) {
            aMedias[i] = resuelto[i].clone(); // Copiamos cada fila: clone de un 2D solo copiaría las referencias
        }
        aMedias[0][0] = 0;
        aMedias[4][4] = 0;
        probar("Con huecos", aMedias);

        // Probamos un número repetido en la fila
        aMedias[0][0] = 3; // Ya hay un 3 en la fila 1
        probar("Fila repetida", aMedias);

        // Probamos un número repetido en la columna
        int[][] columna = new int[9][9];
        columna[0][0] = 7;
        columna[8][0] = 7; // Misma columna, bloques distintos
        probar("Columna repetida", columna);

        // Probamos un número repetido en el bloque
        int[][] bloque = new int[9][9];
        bloque[3][3] = 2;
        bloque[5][5] = 2; // Mismo bloque, distinta fila y columna
        probar("Bloque repetido", bloque);
    }
}
