//Autor: JAPR
//Fecha: 01/Dic/2026
//Realiza un programa que genere un tablero de buscaminas de 8x8 con 10 minas en posiciones aleatorias sin
//repetir (con semilla fija para que salga siempre igual) y calcule el número de cada casilla: cuántas minas
//tiene alrededor. Después, al "abrir" una casilla vacía se descubren en cadena las de alrededor (relleno
//por inundación con recursividad), como en el juego.

//Importamos Random para colocar las minas
import java.util.Random;

//Nombre de la clase
public class TableroBuscaminas {

    // Constantes del tablero
    static final int N = 8;
    static final int MINAS = 10;
    static final int MINA = -1; // Valor especial para las minas

    // MÉTODO PARA GENERAR EL TABLERO
    static int[][] generar(long semilla) {
        int[][] t = new int[N][N];
        Random r = new Random(semilla);
        int puestas = 0;
        // Colocamos las minas al azar
        while (puestas < MINAS) {
            int f = r.nextInt(N);
            int c = r.nextInt(N);
            if (t[f][c] != MINA) { // Si ya había mina volvemos a sortear, así no se repiten
                t[f][c] = MINA;
                puestas++;
            }
        }
        // Calculamos el número de cada casilla que no es mina
        for (int f = 0; f < N; f++) {
            for (int c = 0; c < N; c++) {
                if (t[f][c] != MINA) {
                    t[f][c] = contarAlrededor(t, f, c);
                }
            }
        }
        return t;
    }

    // Método que cuenta las minas que hay alrededor de una casilla
    static int contarAlrededor(int[][] t, int f, int c) {
        int n = 0;
        for (int ff = f - 1; ff <= f + 1; ff++) {
            for (int cc = c - 1; cc <= c + 1; cc++) {
                if (ff >= 0 && ff < N && cc >= 0 && cc < N && t[ff][cc] == MINA) {
                    n++; // La propia casilla nunca es mina aquí, así que no hace falta excluirla
                }
            }
        }
        return n;
    }

    // MÉTODO PARA ABRIR UNA CASILLA
    // Si es un 0, abrimos también las 8 vecinas; la recursividad va propagando la apertura
    static void abrir(int[][] t, boolean[][] abierta, int f, int c) {
        if (f < 0 || f >= N || c < 0 || c >= N || abierta[f][c] || t[f][c] == MINA) {
            return; // Paramos si está fuera del tablero, ya abierta o es una mina
        }
        abierta[f][c] = true;
        if (t[f][c] == 0) {
            for (int df = -1; df <= 1; df++) {
                for (int dc = -1; dc <= 1; dc++) {
                    abrir(t, abierta, f + df, c + dc);
                }
            }
        }
    }

    // Método para mostrar el tablero por pantalla
    static void mostrar(int[][] t, boolean[][] abierta) {
        for (int f = 0; f < N; f++) {
            StringBuilder sb = new StringBuilder();
            for (int c = 0; c < N; c++) {
                char ch;
                if (abierta != null && !abierta[f][c]) ch = '#';       // Casilla tapada
                else if (t[f][c] == MINA) ch = '*';
                else if (t[f][c] == 0) ch = '.';
                else ch = (char) ('0' + t[f][c]);                       // Pasamos el número a carácter: 3 → '3'
                sb.append(ch).append(' ');
            }
            System.out.println(sb);
        }
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Generamos el tablero y mostramos la solución
        int[][] t = generar(2026);
        System.out.println("Solución (* = mina):");
        mostrar(t, null);

        // Buscamos la primera casilla con 0 para abrirla, como haría un jugador con suerte
        boolean[][] abierta = new boolean[N][N];
        int ff = -1, fc = -1;
        for (int f = 0; f < N && ff == -1; f++) {
            for (int c = 0; c < N; c++) {
                if (t[f][c] == 0) {
                    ff = f;
                    fc = c;
                    break;
                }
            }
        }

        // La abrimos y contamos cuántas casillas se han descubierto
        abrir(t, abierta, ff, fc);
        int abiertas = 0;
        for (boolean[] fila : abierta) for (boolean a : fila) if (a) abiertas++;
        System.out.println("\nTras abrir (" + (ff + 1) + "," + (fc + 1) + "): " + abiertas + " casillas descubiertas");
        mostrar(t, abierta);

        // Comprobamos que hay el número de minas correcto
        int minas = 0;
        for (int[] fila : t) for (int v : fila) if (v == MINA) minas++;
        System.out.println("\nMinas en el tablero: " + minas);
    }
}
