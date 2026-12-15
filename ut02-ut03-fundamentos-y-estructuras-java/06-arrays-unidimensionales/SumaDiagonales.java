//Autor: JAPR
//Fecha: 15/Dic/2026
//Realiza un programa que sume las dos diagonales de una matriz cuadrada.
//Si la matriz tiene tamaño impar, el elemento del centro solo se suma una vez.

//Nombre de la clase
public class SumaDiagonales {

    // Método que suma las diagonales
    static int sumaDiagonales(int[][] m) {
        int n = m.length;
        int suma = 0;
        for (int i = 0; i < n; i++) {
            suma += m[i][i];                              // Diagonal principal
            if (i != n - 1 - i) suma += m[i][n - 1 - i];  // Diagonal secundaria, saltando el centro
        }
        return suma;
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Declaramos los casos de prueba y lo que esperamos
        int[][][] casos = {{{1, 2, 3}, {4, 5, 6}, {7, 8, 9}}, {{1, 2}, {3, 4}}, {{5}}};
        int[] esperado = {25, 10, 5};
        int fallos = 0;

        // Recorremos los casos y comparamos
        System.out.println("---SUMA DE DIAGONALES---");
        for (int i = 0; i < casos.length; i++) {
            int r = sumaDiagonales(casos[i]);
            System.out.println("Matriz " + casos[i].length + "x" + casos[i].length + " -> " + r);
            if (r != esperado[i]) fallos++;
        }

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
