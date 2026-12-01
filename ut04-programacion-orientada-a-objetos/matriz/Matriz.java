//Autor: JAPR
//Fecha: 29/Nov/2026
//Clase Matriz.java
//Matriz de números reales que sabe sumar, multiplicar, trasponer y calcular su determinante.

//Carpeta a la que pertenece
package matriz;

//Nombre de la clase
public class Matriz {

    // 1.Atributos
    private final double[][] datos; // Array de arrays: datos[fila][columna]
    private final int filas;
    private final int columnas;

    // 2.Constructores
    // Matriz de ceros con las dimensiones indicadas
    public Matriz(int filas, int columnas) {
        // Comprobamos las dimensiones
        if (filas <= 0 || columnas <= 0) {
            throw new IllegalArgumentException("Dimensiones no válidas: " + filas + "x" + columnas);
        }
        this.filas = filas;
        this.columnas = columnas;
        this.datos = new double[filas][columnas]; // Java la rellena con 0.0
    }

    // Matriz a partir de un array de arrays
    public Matriz(double[][] valores) {
        this(valores.length, valores.length == 0 ? 0 : valores[0].length); // Si está vacío, el otro constructor lanza el error
        for (int i = 0; i < filas; i++) {
            if (valores[i].length != columnas) { // Un array 2D en Java puede tener filas de distinto tamaño
                throw new IllegalArgumentException("La fila " + i + " no mide " + columnas);
            }
            // arraycopy copia los valores: si guardáramos valores directamente, cambiarlo fuera cambiaría la matriz
            System.arraycopy(valores[i], 0, datos[i], 0, columnas);
        }
    }

    // Creamos la matriz identidad de tamaño n
    public static Matriz identidad(int n) {
        Matriz m = new Matriz(n, n);
        for (int i = 0; i < n; i++) {
            m.datos[i][i] = 1; // Unos en la diagonal
        }
        return m;
    }

    // 3.Getters y Setters
    // Método privado que comprueba que la posición existe
    private void comprobar(int i, int j) {
        if (i < 0 || i >= filas || j < 0 || j >= columnas) {
            throw new IndexOutOfBoundsException("(" + i + ", " + j + ") fuera de " + filas + "x" + columnas);
        }
    }

    public double get(int i, int j) {
        comprobar(i, j);
        return datos[i][j];
    }

    public void set(int i, int j, double valor) {
        comprobar(i, j);
        datos[i][j] = valor;
    }

    // 4.Métodos
    // MÉTODO PARA SUMAR
    public Matriz sumar(Matriz o) {
        // Comprobamos que tienen las mismas dimensiones
        if (filas != o.filas || columnas != o.columnas) {
            throw new IllegalArgumentException("Para sumar hacen falta las mismas dimensiones");
        }
        // Sumamos celda a celda
        Matriz r = new Matriz(filas, columnas);
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                r.datos[i][j] = datos[i][j] + o.datos[i][j];
            }
        }
        return r;
    }

    // MÉTODO PARA MULTIPLICAR
    // (m×n) · (n×p) = (m×p). Cada celda es la fila de una por la columna de la otra
    public Matriz multiplicar(Matriz o) {
        // Comprobamos que las dimensiones encajan
        if (columnas != o.filas) {
            throw new IllegalArgumentException("No se puede multiplicar " + filas + "x" + columnas + " por " + o.filas + "x" + o.columnas);
        }
        Matriz r = new Matriz(filas, o.columnas);
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < o.columnas; j++) {
                double suma = 0;
                for (int k = 0; k < columnas; k++) { // Triple bucle: O(n³)
                    suma += datos[i][k] * o.datos[k][j];
                }
                r.datos[i][j] = suma;
            }
        }
        return r;
    }

    // MÉTODO DE LA TRASPUESTA
    public Matriz traspuesta() {
        Matriz r = new Matriz(columnas, filas); // Intercambiamos las dimensiones
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                r.datos[j][i] = datos[i][j];
            }
        }
        return r;
    }

    // MÉTODO DEL DETERMINANTE
    // Desarrollo por la primera fila: suma de a(0,j) · (-1)^j · det(menor sin fila 0 y columna j)
    public double determinante() {
        if (filas != columnas) {
            throw new IllegalStateException("Solo las matrices cuadradas tienen determinante");
        }
        if (filas == 1) {
            return datos[0][0]; // Caso base
        }
        double det = 0;
        for (int j = 0; j < columnas; j++) {
            double signo = (j % 2 == 0) ? 1 : -1;
            det += signo * datos[0][j] * menor(0, j).determinante(); // Llamada recursiva con una matriz más pequeña
        }
        return det;
    }

    // Método que devuelve la matriz sin la fila f ni la columna c
    private Matriz menor(int f, int c) {
        Matriz m = new Matriz(filas - 1, columnas - 1);
        int fi = 0;
        for (int i = 0; i < filas; i++) {
            if (i == f) continue; // Saltamos la fila quitada
            int cj = 0;
            for (int j = 0; j < columnas; j++) {
                if (j == c) continue; // Saltamos la columna quitada
                m.datos[fi][cj++] = datos[i][j];
            }
            fi++;
        }
        return m;
    }

    // 5.equals, hashCode y toString
    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Matriz)) return false;
        Matriz m = (Matriz) o;
        if (filas != m.filas || columnas != m.columnas) return false;
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                if (Math.abs(datos[i][j] - m.datos[i][j]) > 1e-9) return false; // Comparamos con margen por el redondeo
            }
        }
        return true;
    }

    @Override
    public int hashCode() {
        return 31 * filas + columnas; // Coherente con equals (que admite un margen): solo usamos las dimensiones
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (double[] fila : datos) {
            for (double x : fila) {
                sb.append(String.format("%8.2f", x)); // 8 caracteres por celda para que las columnas salgan alineadas
            }
            sb.append('\n');
        }
        return sb.toString();
    }
}
