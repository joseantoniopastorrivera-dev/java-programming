//Autor: JAPR
//Fecha: 01/Dic/2026
//Un cuadrado mágico de orden n tiene los números del 1 al n² y todas sus filas, columnas y las dos
//diagonales suman lo mismo: n·(n²+1)/2. Realiza un programa que lo construya para n impar con el método
//siamés (empezar arriba en el centro e ir en diagonal hacia arriba a la derecha) y escribe un método
//que compruebe si cualquier matriz es un cuadrado mágico.

//Nombre de la clase
public class CuadradoMagico {

    // MÉTODO SIAMÉS
    static int[][] siames(int n) {
        // Comprobamos que n es impar
        if (n % 2 == 0 || n < 1) {
            throw new IllegalArgumentException("El método siamés solo vale para n impar: " + n);
        }
        // Declaramos la matriz y empezamos en el centro de la primera fila
        int[][] m = new int[n][n];
        int f = 0;
        int c = n / 2;
        // Colocamos los números del 1 al n²
        for (int k = 1; k <= n * n; k++) {
            m[f][c] = k;
            int nf = (f - 1 + n) % n; // Subimos dando la vuelta: sumamos n para evitar el negativo antes del %
            int nc = (c + 1) % n;     // Vamos a la derecha dando la vuelta
            if (m[nf][nc] != 0) {     // Si está ocupada, bajamos una casilla en su lugar
                nf = (f + 1) % n;
                nc = c;
            }
            f = nf;
            c = nc;
        }
        return m;
    }

    // MÉTODO PARA COMPROBAR SI ES MÁGICO
    static boolean esMagico(int[][] m) {
        // Declaramos variables
        int n = m.length;
        // Comprobamos antes de sumar que hay filas y que todas miden n: al sumar la columna i leemos m[j][i]
        // de todas las filas, y una fila más corta daría ArrayIndexOutOfBoundsException
        if (n == 0) return false;
        for (int[] fila : m) {
            if (fila.length != n) return false;
        }
        int objetivo = n * (n * n + 1) / 2;
        boolean[] usados = new boolean[n * n + 1];
        int diag1 = 0, diag2 = 0;
        // Recorremos la matriz sumando filas, columnas y diagonales
        for (int i = 0; i < n; i++) {
            int fila = 0, col = 0;
            for (int j = 0; j < n; j++) {
                int v = m[i][j];
                if (v < 1 || v > n * n || usados[v]) return false; // Tienen que ir del 1 al n², sin repetir
                usados[v] = true;
                fila += v;
                col += m[j][i];
            }
            if (fila != objetivo || col != objetivo) return false;
            diag1 += m[i][i];
            diag2 += m[i][n - 1 - i];
        }
        return diag1 == objetivo && diag2 == objetivo;
    }

    // Método para mostrar la matriz por pantalla
    static void mostrar(int[][] m) {
        for (int[] fila : m) {
            StringBuilder sb = new StringBuilder();
            for (int v : fila) sb.append(String.format("%4d", v));
            System.out.println(sb);
        }
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Construimos y mostramos el de orden 5
        int[][] m5 = siames(5);
        mostrar(m5);
        System.out.println("Constante mágica de orden 5: " + 5 * (25 + 1) / 2 + " | ¿Es mágico? " + esMagico(m5));

        // Comprobamos todos los impares hasta 15
        for (int n = 1; n <= 15; n += 2) {
            System.out.print("n=" + n + ": " + esMagico(siames(n)) + "  ");
        }
        System.out.println();

        // Probamos con un cuadrado conocido y con uno falso
        int[][] durero = {{16, 3, 2, 13}, {5, 10, 11, 8}, {9, 6, 7, 12}, {4, 15, 14, 1}}; // Orden 4, el del grabado de Durero
        System.out.println("Cuadrado de Durero (orden 4): " + esMagico(durero));
        int[][] falso = {{2, 7, 6}, {9, 5, 1}, {4, 3, 9}}; // Repite el 9
        System.out.println("Matriz con un número repetido: " + esMagico(falso));
        System.out.println("Matriz con una fila vacía: " + esMagico(new int[][] {{1, 2}, {}})); // Una fila corta da false, no una excepción
        System.out.println("Matriz sin filas: " + esMagico(new int[0][]));

        // Probamos el error con un n par
        try {
            siames(4);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
