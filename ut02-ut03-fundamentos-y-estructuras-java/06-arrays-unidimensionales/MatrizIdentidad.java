//Autor: JAPR
//Fecha: 15/Dic/2026
//Realiza un programa que diga si una matriz cuadrada es la identidad: unos en la diagonal
//principal y ceros en todo lo demás.

//Nombre de la clase
public class MatrizIdentidad {

    // Método que comprueba si la matriz es la identidad
    static boolean esIdentidad(int[][] m) {
        for (int i = 0; i < m.length; i++) {
            for (int j = 0; j < m[i].length; j++) {
                int debe = (i == j) ? 1 : 0; // En la diagonal debe haber un 1, fuera un 0
                if (m[i][j] != debe) return false;
            }
        }
        return true;
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Declaramos los casos de prueba y lo que esperamos
        int[][][] casos = {{{1, 0}, {0, 1}}, {{1, 0, 0}, {0, 1, 0}, {0, 0, 1}}, {{1, 1}, {0, 1}}, {{2}}};
        boolean[] esperado = {true, true, false, false};
        int fallos = 0;

        // Recorremos los casos y comparamos
        System.out.println("---MATRIZ IDENTIDAD---");
        for (int i = 0; i < casos.length; i++) {
            boolean r = esIdentidad(casos[i]);
            System.out.println("Caso " + (i + 1) + " -> " + r);
            if (r != esperado[i]) fallos++;
        }

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
