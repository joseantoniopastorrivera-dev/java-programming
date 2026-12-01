//Autor: JAPR
//Fecha: 30/Nov/2026
//Realiza el juego de 4 en raya para dos jugadores en un tablero de 6 filas y 7 columnas. Las fichas caen
//a la fila libre más baja de la columna elegida. Gana quien junte 4 en horizontal, vertical o diagonal;
//si se llena el tablero, es empate. Valida la columna (número, rango y que no esté llena). Si se pasa
//"demo" como argumento, juega una partida de prueba fija.

//Importamos el scanner
import java.util.Scanner;

//Nombre de la clase
public class ConectaCuatro {

    // Constantes con el tamaño del tablero
    static final int FILAS = 6;
    static final int COLUMNAS = 7;

    // MÉTODO PARA SOLTAR LA FICHA
    // Metemos la ficha en la columna y devolvemos la fila donde cae, o -1 si está llena
    static int soltar(char[][] t, int col, char ficha) {
        for (int f = FILAS - 1; f >= 0; f--) { // Recorremos desde abajo hacia arriba
            if (t[f][col] == '.') {
                t[f][col] = ficha;
                return f;
            }
        }
        return -1;
    }

    // Método que cuenta fichas iguales seguidas desde (f, c) en la dirección (df, dc), sin contar la de partida
    static int contar(char[][] t, int f, int c, int df, int dc) {
        char ficha = t[f][c];
        int n = 0;
        int ff = f + df;
        int cc = c + dc;
        while (ff >= 0 && ff < FILAS && cc >= 0 && cc < COLUMNAS && t[ff][cc] == ficha) {
            n++;
            ff += df;
            cc += dc;
        }
        return n;
    }

    // MÉTODO PARA COMPROBAR SI GANA
    // Solo hace falta mirar alrededor de la última ficha, porque es la única que puede haber hecho 4
    static boolean gana(char[][] t, int f, int c) {
        int[][] direcciones = {{0, 1}, {1, 0}, {1, 1}, {1, -1}}; // Horizontal, vertical y dos diagonales
        for (int[] d : direcciones) {
            // Sumamos los dos sentidos de la línea más la propia ficha
            if (1 + contar(t, f, c, d[0], d[1]) + contar(t, f, c, -d[0], -d[1]) >= 4) {
                return true;
            }
        }
        return false;
    }

    // Método para mostrar el tablero por pantalla
    static void mostrar(char[][] t) {
        for (char[] fila : t) {
            System.out.println(" " + new String(fila).replace("", " ").trim());
        }
        System.out.println(" 1 2 3 4 5 6 7");
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Creamos el tablero vacío
        char[][] t = new char[FILAS][COLUMNAS];
        for (char[] fila : t) {
            java.util.Arrays.fill(fila, '.'); // Rellenamos cada fila con '.' (casilla vacía)
        }

        // Declaramos variables
        boolean demo = args.length > 0 && args[0].equals("demo");
        int[] jugadasDemo = {4, 4, 5, 5, 6, 6, 7}; // En la demo, X hace 4 en horizontal en la fila de abajo
        int indiceDemo = 0;

        // Activamos el scanner
        Scanner sc = new Scanner(System.in);
        char turno = 'X';

        // Bucle del juego: como mucho, tantas jugadas como casillas
        for (int jugada = 0; jugada < FILAS * COLUMNAS; jugada++) {
            mostrar(t);
            int col;
            if (demo) {
                // En la demo cogemos la siguiente jugada fija
                col = jugadasDemo[indiceDemo++] - 1;
                System.out.println("Juega " + turno + " en la columna " + (col + 1));
            } else {
                // Pedimos la columna
                System.out.print("Turno de " + turno + ", columna (1-7): ");
                if (!sc.hasNextLine()) return;
                String linea = sc.nextLine().trim();
                if (!linea.matches("[1-7]")) { // Tiene que ser un solo dígito entre 1 y 7
                    System.out.println("Escribe un número del 1 al 7.");
                    jugada--; // No cuenta como jugada
                    continue;
                }
                col = Integer.parseInt(linea) - 1; // El usuario cuenta desde 1 y el array desde 0
            }
            // Soltamos la ficha
            int fila = soltar(t, col, turno);
            if (fila == -1) {
                System.out.println("Esa columna está llena.");
                jugada--;
                continue;
            }
            // Comprobamos si ha ganado
            if (gana(t, fila, col)) {
                mostrar(t);
                System.out.println("¡Gana " + turno + "!");
                return;
            }
            turno = (turno == 'X') ? 'O' : 'X'; // Cambiamos de turno
        }

        // Si salimos del bucle, el tablero está lleno
        mostrar(t);
        System.out.println("Empate: tablero lleno.");
    }
}
