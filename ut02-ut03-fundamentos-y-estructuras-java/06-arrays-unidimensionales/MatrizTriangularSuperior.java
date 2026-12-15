//Autor: JAPR
//Fecha: 15/Dic/2026
//Realiza un programa que diga si una matriz cuadrada es triangular superior, es decir,
//si todo lo que queda por debajo de la diagonal principal son ceros.

//Nombre de la clase
public class MatrizTriangularSuperior {

    // Método que comprueba si la matriz es triangular superior
    static boolean esTriangularSuperior(int[][] m) {
        for (int i = 1; i < m.length; i++) {
            for (int j = 0; j < i; j++) { // Debajo de la diagonal la columna es menor que la fila
                if (m[i][j] != 0) return false;
            }
        }
        return true;
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Declaramos los casos de prueba y lo que esperamos
        int[][][] casos = {{{1, 2}, {0, 3}}, {{1, 2, 3}, {0, 4, 5}, {0, 0, 6}}, {{1, 0}, {2, 1}}, {{5}}};
        boolean[] esperado = {true, true, false, true};
        int fallos = 0;

        // Recorremos los casos y comparamos
        System.out.println("---MATRIZ TRIANGULAR SUPERIOR---");
        for (int i = 0; i < casos.length; i++) {
            boolean r = esTriangularSuperior(casos[i]);
            System.out.println("Caso " + (i + 1) + " -> " + r);
            if (r != esperado[i]) fallos++;
        }

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
