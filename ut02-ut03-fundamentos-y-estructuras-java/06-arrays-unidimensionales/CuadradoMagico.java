//Autor: JAPR
//Fecha: 01/Dic/2026
//CuadradoMagico.java (ampliación de arrays)
//Enunciado: un cuadrado mágico de orden n tiene los números del 1 al n² y todas sus filas,
//columnas y las dos diagonales suman lo mismo: n·(n²+1)/2. Construirlo para n impar con el método
//siamés (empezar arriba en el centro e ir en diagonal hacia arriba a la derecha) y escribir un
//método que compruebe si cualquier matriz es un cuadrado mágico.
//Ejecutar: javac CuadradoMagico.java && java CuadradoMagico

public class CuadradoMagico {

    static int[][] siames(int n) {
        if (n % 2 == 0 || n < 1) {
            throw new IllegalArgumentException("El método siamés solo vale para n impar: " + n);
        }
        int[][] m = new int[n][n];
        int f = 0;
        int c = n / 2; // Centro de la primera fila
        for (int k = 1; k <= n * n; k++) {
            m[f][c] = k;
            int nf = (f - 1 + n) % n; // Arriba, dando la vuelta: +n evita el negativo antes del %
            int nc = (c + 1) % n;     // A la derecha, dando la vuelta
            if (m[nf][nc] != 0) {     // Ocupada: se baja una casilla en su lugar
                nf = (f + 1) % n;
                nc = c;
            }
            f = nf;
            c = nc;
        }
        return m;
    }

    static boolean esMagico(int[][] m) {
        int n = m.length;
        int objetivo = n * (n * n + 1) / 2;
        boolean[] usados = new boolean[n * n + 1];
        int diag1 = 0, diag2 = 0;
        for (int i = 0; i < n; i++) {
            if (m[i].length != n) return false; // Tiene que ser cuadrada
            int fila = 0, col = 0;
            for (int j = 0; j < n; j++) {
                int v = m[i][j];
                if (v < 1 || v > n * n || usados[v]) return false; // Del 1 al n², sin repetir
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

    static void mostrar(int[][] m) {
        for (int[] fila : m) {
            StringBuilder sb = new StringBuilder();
            for (int v : fila) sb.append(String.format("%4d", v));
            System.out.println(sb);
        }
    }

    public static void main(String[] args) {
        int[][] m5 = siames(5);
        mostrar(m5);
        System.out.println("Constante mágica de orden 5: " + 5 * (25 + 1) / 2 + " | ¿Es mágico? " + esMagico(m5));

        for (int n = 1; n <= 15; n += 2) {
            System.out.print("n=" + n + ": " + esMagico(siames(n)) + "  ");
        }
        System.out.println();

        int[][] durero = {{16, 3, 2, 13}, {5, 10, 11, 8}, {9, 6, 7, 12}, {4, 15, 14, 1}}; // Orden 4, el del grabado de Durero
        System.out.println("Cuadrado de Durero (orden 4): " + esMagico(durero));
        int[][] falso = {{2, 7, 6}, {9, 5, 1}, {4, 3, 9}}; // Repite el 9
        System.out.println("Matriz con un número repetido: " + esMagico(falso));
        try {
            siames(4);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
