//Autor: JAPR
//Fecha: 01/Dic/2026
//Clase PruebaDispersa.java
//Prueba una matriz dispersa enorme y comprueba sus operaciones contra una matriz normal pequeña.

//Carpeta a la que pertenece
package matriz_dispersa;

//Importamos las clases que necesitamos
import java.util.Arrays;
import java.util.Random;

//Nombre de la clase
public class PruebaDispersa {

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // PRUEBA 1: una matriz enorme con pocos valores
        System.out.println("--- Matriz enorme ---");
        int n = 100_000;
        MatrizDispersa grande = new MatrizDispersa(n, n);
        for (int i = 0; i < n; i += 1000) {
            grande.set(i, i, 2.0);        // Ponemos unos cuantos valores en la diagonal
        }
        grande.set(99_999, 0, 7.5);
        System.out.println("Valores guardados: " + grande.noCeros());
        System.out.printf("Densidad: %.10f %%%n", grande.densidad() * 100);
        System.out.printf("Un double[][] de %dx%d ocuparía unos %.0f GB%n", n, n, (double) n * n * 8 / 1e9);
        System.out.println("get(500, 500) = " + grande.get(500, 500) + " | get(1000, 1000) = " + grande.get(1000, 1000));

        // La multiplicamos por un vector de unos
        double[] unos = new double[n];
        Arrays.fill(unos, 1.0);
        double[] r = grande.multiplicarPorVector(unos);
        System.out.println("Fila 99.999 por un vector de unos: " + r[99_999]); // Debería dar 7,5 (columna 0)

        // PRUEBA 2: rellenamos a la vez una matriz normal y una dispersa con los mismos valores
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

        // Comparamos el producto por vector
        double[] vec = {1, -2, 0.5, 3, 1};
        double[] esperado = new double[6];
        for (int f = 0; f < 6; f++) {
            for (int c = 0; c < 5; c++) {
                esperado[f] += normal[f][c] * vec[c];
            }
        }
        System.out.println("¿Producto por vector igual? " + Arrays.equals(esperado, d.multiplicarPorVector(vec)));

        // Comparamos la traspuesta
        boolean trasOk = true;
        MatrizDispersa t = d.trasponer();
        for (int f = 0; f < 6; f++) {
            for (int c = 0; c < 5; c++) {
                if (t.get(c, f) != normal[f][c]) trasOk = false;
            }
        }
        System.out.println("¿Traspuesta correcta? " + trasOk);

        // Sumamos la matriz y su opuesta: tiene que quedar vacía
        MatrizDispersa negativa = new MatrizDispersa(6, 5);
        for (int f = 0; f < 6; f++) {
            for (int c = 0; c < 5; c++) {
                negativa.set(f, c, -normal[f][c]);
            }
        }
        System.out.println("Valores tras sumar la matriz y su opuesta: " + d.sumar(negativa).noCeros()); // Todo se anula

        // Probamos el error de una posición fuera de la matriz
        try {
            grande.get(n, 0);
        } catch (IndexOutOfBoundsException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
