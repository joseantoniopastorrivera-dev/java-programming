//Autor: JAPR
//Fecha: 06/Dic/2026
//Escribe un programa que busque los puntos de silla de una matriz: elementos que son el mínimo de su fila
//y a la vez el máximo de su columna. Devuelve cuántos hay y muestra su posición.
//Ejemplo: en {{8,3,7},{6,1,5},{4,2,2}} el 3 (fila 0, columna 1) es punto de silla.

//Nombre de la clase
public class PuntoDeSilla {

    // MÉTODO QUE CUENTA (Y MUESTRA) LOS PUNTOS DE SILLA
    static int puntosDeSilla(int[][] m) {
        int encontrados = 0;
        for (int i = 0; i < m.length; i++) {
            for (int j = 0; j < m[i].length; j++) {
                int valor = m[i][j];
                // ¿Es el mínimo de su fila?
                boolean minFila = true;
                for (int k = 0; k < m[i].length; k++) {
                    if (m[i][k] < valor) {
                        minFila = false;
                        break;
                    }
                }
                // ¿Es el máximo de su columna? Solo lo miramos si lo anterior se cumple
                boolean maxColumna = minFila;
                for (int k = 0; maxColumna && k < m.length; k++) {
                    if (m[k][j] > valor) {
                        maxColumna = false;
                    }
                }
                if (maxColumna) {
                    System.out.println("Punto de silla: " + valor + " en (" + i + ", " + j + ")");
                    encontrados++;
                }
            }
        }
        return encontrados;
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {
        int fallos = 0;

        System.out.println("---PUNTOS DE SILLA---");
        int[][] a = {{8, 3, 7}, {6, 1, 5}, {4, 2, 2}};
        System.out.println("Matriz A:");
        if (puntosDeSilla(a) != 1) fallos++;

        int[][] b = {{1, 2}, {2, 1}}; // Ningún mínimo de fila es máximo de su columna
        System.out.println("Matriz B:");
        if (puntosDeSilla(b) != 0) fallos++;

        int[][] c = {{5, 5}, {5, 5}}; // Con todos iguales, todos cumplen
        System.out.println("Matriz C:");
        if (puntosDeSilla(c) != 4) fallos++;

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
