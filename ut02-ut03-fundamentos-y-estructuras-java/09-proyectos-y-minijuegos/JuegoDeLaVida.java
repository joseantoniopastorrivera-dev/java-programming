//Autor: JAPR
//Fecha: 30/Nov/2026
//Realiza un programa que simule el Juego de la Vida de Conway en un tablero de 10x10 que NO da la vuelta
//por los bordes. En cada generación, una célula viva con 2 o 3 vecinas sigue viva; una muerta con
//exactamente 3 vecinas nace; el resto muere o sigue muerta. Muestra varias generaciones de un "planeador"
//y comprueba que un "parpadeador" vuelve a su forma cada 2 generaciones.

//Importamos Arrays para comparar los tableros
import java.util.Arrays;

//Nombre de la clase
public class JuegoDeLaVida {

    // MÉTODO PARA CONTAR VECINAS
    // Contamos las vecinas vivas de (f, c) mirando las 8 casillas de alrededor
    static int vecinas(boolean[][] t, int f, int c) {
        int n = 0;
        for (int df = -1; df <= 1; df++) {
            for (int dc = -1; dc <= 1; dc++) {
                if (df == 0 && dc == 0) {
                    continue; // Saltamos la propia célula porque no es vecina suya
                }
                int ff = f + df;
                int cc = c + dc;
                // Fuera del tablero no hay células: comprobamos los límites antes de leer
                if (ff >= 0 && ff < t.length && cc >= 0 && cc < t[0].length && t[ff][cc]) {
                    n++;
                }
            }
        }
        return n;
    }

    // MÉTODO DE LA SIGUIENTE GENERACIÓN
    // La calculamos en un tablero NUEVO: si cambiáramos el mismo,
    // las células ya actualizadas alterarían el recuento de las siguientes
    static boolean[][] siguiente(boolean[][] t) {
        boolean[][] nuevo = new boolean[t.length][t[0].length];
        for (int f = 0; f < t.length; f++) {
            for (int c = 0; c < t[0].length; c++) {
                int v = vecinas(t, f, c);
                nuevo[f][c] = t[f][c] ? (v == 2 || v == 3) : (v == 3); // Aplicamos las reglas de Conway
            }
        }
        return nuevo;
    }

    // Método para mostrar el tablero por pantalla
    static void mostrar(boolean[][] t, int generacion) {
        System.out.println("Generación " + generacion + ":");
        for (boolean[] fila : t) {
            StringBuilder sb = new StringBuilder();
            for (boolean viva : fila) {
                sb.append(viva ? "# " : ". ");
            }
            System.out.println(sb);
        }
    }

    // Método que crea un tablero de tamaño n con las células vivas indicadas como pares {fila, columna}
    static boolean[][] tablero(int n, int[][] vivas) {
        boolean[][] t = new boolean[n][n]; // Java lo rellena con false: todas muertas
        for (int[] p : vivas) {
            t[p[0]][p[1]] = true;
        }
        return t;
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Planeador: avanza una casilla en diagonal cada 4 generaciones
        boolean[][] t = tablero(10, new int[][] {{0, 1}, {1, 2}, {2, 0}, {2, 1}, {2, 2}});
        boolean[][] generacion4 = null;
        for (int g = 0; g <= 4; g++) {
            mostrar(t, g);
            if (g == 4) {
                generacion4 = t; // Guardamos la generación 4 antes de calcular la 5
            }
            t = siguiente(t);
        }

        // Parpadeador: tres en raya que alterna entre horizontal y vertical
        boolean[][] p0 = tablero(5, new int[][] {{2, 1}, {2, 2}, {2, 3}});
        boolean[][] p1 = siguiente(p0);
        boolean[][] p2 = siguiente(p1);
        // deepEquals compara arrays de arrays por contenido (equals solo miraría la referencia)
        System.out.println("¿El parpadeador cambia en la generación 1? " + !Arrays.deepEquals(p0, p1));
        System.out.println("¿Vuelve a su forma en la generación 2? " + Arrays.deepEquals(p0, p2));

        // Comprobamos que el planeador se ha movido una casilla abajo y otra a la derecha
        int fallos = 0;
        boolean[][] esperado = tablero(10, new int[][] {{1, 2}, {2, 3}, {3, 1}, {3, 2}, {3, 3}});
        if (!Arrays.deepEquals(generacion4, esperado)) fallos++;
        if (Arrays.deepEquals(p0, p1) || !Arrays.deepEquals(p0, p2)) fallos++;

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
