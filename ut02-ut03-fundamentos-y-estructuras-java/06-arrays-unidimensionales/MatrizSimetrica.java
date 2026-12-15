//Autor: JAPR
//Fecha: 15/Dic/2026
//Realiza un programa que diga si una matriz cuadrada es simétrica, es decir, si m[i][j] es igual
//a m[j][i] para todas las posiciones.

//Nombre de la clase
public class MatrizSimetrica {

    // Método que comprueba si la matriz es simétrica
    static boolean esSimetrica(int[][] m) {
        for (int i = 0; i < m.length; i++) {
            for (int j = i + 1; j < m.length; j++) { // Solo miramos encima de la diagonal: lo de abajo es su reflejo
                if (m[i][j] != m[j][i]) return false;
            }
        }
        return true;
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Declaramos los casos de prueba y lo que esperamos
        int[][][] casos = {{{1, 2}, {2, 1}}, {{1, 7, 3}, {7, 4, 5}, {3, 5, 6}}, {{1, 2}, {3, 1}}, {{8}}};
        boolean[] esperado = {true, true, false, true};
        int fallos = 0;

        // Recorremos los casos y comparamos
        System.out.println("---MATRIZ SIMÉTRICA---");
        for (int i = 0; i < casos.length; i++) {
            boolean r = esSimetrica(casos[i]);
            System.out.println("Caso " + (i + 1) + " -> " + r);
            if (r != esperado[i]) fallos++;
        }

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
