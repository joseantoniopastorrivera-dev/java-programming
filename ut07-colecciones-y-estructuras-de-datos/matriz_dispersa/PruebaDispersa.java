//Autor: JAPR
//Fecha: 01/Dic/2026
//Programa PruebaDispersa.java

package matriz_dispersa;

import java.util.Arrays;
import java.util.Random;

public class PruebaDispersa {
    public static void main(String[] args) {
        System.out.println("--- Matriz enorme ---");
        int n = 100_000;
        MatrizDispersa grande = new MatrizDispersa(n, n);
        for (int i = 0; i < n; i += 1000) {
            grande.set(i, i, 2.0);        // Unos cuantos valores en la diagonal
        }
        grande.set(99_999, 0, 7.5);
        System.out.println("Valores guardados: " + grande.noCeros());
        System.out.printf("Densidad: %.10f %%%n", grande.densidad() * 100);
        System.out.printf("Un double[][] de %dx%d ocuparía unos %.0f GB%n", n, n, (double) n * n * 8 / 1e9);
        System.out.println("get(500, 500) = " + grande.get(500, 500) + " | get(1000, 1000) = " + grande.get(1000, 1000));

        double[] unos = new double[n];
        Arrays.fill(unos, 1.0);
        double[] r = grande.multiplicarPorVector(unos);
        System.out.println("Fila 99.999 por un vector de unos: " + r[99_999]); // 7,5 (columna 0)

        System.out.println("\n--- Comprobación con una matriz normal 6x5 ---");
        Random azar = new Random(2026);
        double[][] normal = new double[6][5];
        MatrizDispersa d = new MatrizDispersa(6, 5);
        for (int k = 0; k < 8; k++) {
            int f = azar.nextInt(6), c = azar.nextInt(5);
            double v = 1 + azar.nextInt(9);
            normal[f][c] = v;
            d.set(f, c, v);
        }
        double[] vec = {1, -2, 0.5, 3, 1};
        double[] esperado = new double[6];
        for (int f = 0; f < 6; f++) {
            for (int c = 0; c < 5; c++) {
                esperado[f] += normal[f][c] * vec[c];
            }
        }
        System.out.println("¿Producto por vector igual? " + Arrays.equals(esperado, d.multiplicarPorVector(vec)));

        boolean trasOk = true;
        MatrizDispersa t = d.trasponer();
        for (int f = 0; f < 6; f++) {
            for (int c = 0; c < 5; c++) {
                if (t.get(c, f) != normal[f][c]) trasOk = false;
            }
        }
        System.out.println("¿Traspuesta correcta? " + trasOk);

        MatrizDispersa negativa = new MatrizDispersa(6, 5);
        for (int f = 0; f < 6; f++) {
            for (int c = 0; c < 5; c++) {
                negativa.set(f, c, -normal[f][c]);
            }
        }
        System.out.println("Valores tras sumar la matriz y su opuesta: " + d.sumar(negativa).noCeros()); // Todo se anula

        try {
            grande.get(n, 0);
        } catch (IndexOutOfBoundsException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
