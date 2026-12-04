//Autor: JAPR
//Fecha: 30/Nov/2026
//Realiza un programa que rellene una matriz de N filas y M columnas con los números 1, 2, 3… siguiendo
//una espiral en el sentido de las agujas del reloj desde la esquina superior izquierda, y después recorra
//cualquier matriz en espiral devolviendo sus valores en un array. Comprueba que recorrer en espiral la
//matriz rellenada da 1, 2, 3… en orden, para varios tamaños.

//Importamos Arrays para mostrar el array
import java.util.Arrays;

//Nombre de la clase
public class MatrizEspiral {

    // MÉTODO PARA RECORRER EN ESPIRAL
    // Usamos cuatro límites que se van cerrando: arriba, abajo, izquierda y derecha
    static int[] recorrer(int[][] m) {
        // Declaramos variables
        int filas = m.length;
        int cols = m[0].length;
        int[] r = new int[filas * cols];
        int k = 0;
        int arriba = 0, abajo = filas - 1, izq = 0, der = cols - 1; // Declaramos los cuatro límites en una línea
        // Damos vueltas mientras quede algo por recorrer
        while (arriba <= abajo && izq <= der) {
            for (int c = izq; c <= der; c++) r[k++] = m[arriba][c];   // → fila de arriba
            arriba++;
            for (int f = arriba; f <= abajo; f++) r[k++] = m[f][der]; // ↓ columna derecha
            der--;
            if (arriba <= abajo) {                                    // Si queda alguna fila
                for (int c = der; c >= izq; c--) r[k++] = m[abajo][c]; // ← fila de abajo
                abajo--;
            }
            if (izq <= der) {                                         // Si queda alguna columna
                for (int f = abajo; f >= arriba; f--) r[k++] = m[f][izq]; // ↑ columna izquierda
                izq++;
            }
        }
        return r;
    }

    // MÉTODO PARA RELLENAR EN ESPIRAL
    // Es el mismo recorrido, pero escribiendo en vez de leer
    static int[][] rellenar(int filas, int cols) {
        int[][] m = new int[filas][cols];
        int n = 1;
        int arriba = 0, abajo = filas - 1, izq = 0, der = cols - 1;
        while (arriba <= abajo && izq <= der) {
            for (int c = izq; c <= der; c++) m[arriba][c] = n++;
            arriba++;
            for (int f = arriba; f <= abajo; f++) m[f][der] = n++;
            der--;
            if (arriba <= abajo) {
                for (int c = der; c >= izq; c--) m[abajo][c] = n++;
                abajo--;
            }
            if (izq <= der) {
                for (int f = abajo; f >= arriba; f--) m[f][izq] = n++;
                izq++;
            }
        }
        return m;
    }

    // Método para mostrar la matriz por pantalla
    static void mostrar(int[][] m) {
        for (int[] fila : m) {
            StringBuilder sb = new StringBuilder();
            for (int x : fila) {
                sb.append(String.format("%4d", x));
            }
            System.out.println(sb);
        }
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Mostramos dos espirales de ejemplo
        System.out.println("Espiral 4x5:");
        mostrar(rellenar(4, 5));
        System.out.println("\nEspiral 5x5:");
        mostrar(rellenar(5, 5));

        // Recorremos una matriz de ejemplo
        int[][] ejemplo = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        System.out.println("\nRecorrido en espiral de [[1,2,3],[4,5,6],[7,8,9]]: " + Arrays.toString(recorrer(ejemplo)));

        // Comprobamos que rellenar y recorrer dan 1..n en orden, también en matrices de 1 fila o 1 columna
        int fallos = 0;
        for (int f = 1; f <= 8; f++) {
            for (int c = 1; c <= 8; c++) {
                int[] r = recorrer(rellenar(f, c));
                for (int i = 0; i < r.length; i++) {
                    if (r[i] != i + 1) {
                        fallos++;
                        break; // Salimos porque ya sabemos que este tamaño falla
                    }
                }
            }
        }
        System.out.println("Comprobación de 64 tamaños (1x1 a 8x8): " + fallos + " fallos");
        if (!Arrays.equals(recorrer(ejemplo), new int[] {1, 2, 3, 6, 9, 8, 7, 4, 5})) fallos++;

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
