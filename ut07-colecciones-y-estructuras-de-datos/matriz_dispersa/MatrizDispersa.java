//Autor: JAPR
//Fecha: 01/Dic/2026
//Clase MatrizDispersa.java
//Matriz que solo guarda los valores distintos de 0 en un HashMap: get, set, sumar, multiplicar por vector y trasponer.

//Carpeta a la que pertenece
package matriz_dispersa;

//Importamos las clases que necesitamos
import java.util.HashMap;
import java.util.Map;

//Nombre de la clase
public class MatrizDispersa {

    // 1.Atributos
    private final int filas;
    private final int columnas;
    // Solo los valores distintos de 0. Clave: la posición en un long (cabe aunque filas·columnas pase de int)
    private final Map<Long, Double> valores = new HashMap<>();

    // 2.Constructor
    public MatrizDispersa(int filas, int columnas) {
        if (filas <= 0 || columnas <= 0) {
            throw new IllegalArgumentException("Dimensiones no válidas");
        }
        this.filas = filas;
        this.columnas = columnas;
    }

    // 3.Métodos
    // Método privado que convierte (fila, columna) en la clave del mapa
    private long clave(int f, int c) {
        if (f < 0 || f >= filas || c < 0 || c >= columnas) {
            throw new IndexOutOfBoundsException("(" + f + ", " + c + ") fuera de " + filas + "x" + columnas);
        }
        return (long) f * columnas + c; // El cast a long va antes de multiplicar: si no, desbordaría el int
    }

    // Leemos una casilla
    public double get(int f, int c) {
        return valores.getOrDefault(clave(f, c), 0.0); // Lo que no está guardado vale 0
    }

    // Escribimos una casilla
    public void set(int f, int c, double v) {
        long k = clave(f, c);
        if (v == 0) {
            valores.remove(k); // Guardar un 0 sería gastar memoria para nada
        } else {
            valores.put(k, v);
        }
    }

    // Devolvemos cuántos valores hay guardados
    public int noCeros() {
        return valores.size();
    }

    // Calculamos qué parte de la matriz está ocupada
    public double densidad() {
        return valores.size() / ((double) filas * columnas);
    }

    // MÉTODO PARA SUMAR
    public MatrizDispersa sumar(MatrizDispersa o) {
        if (filas != o.filas || columnas != o.columnas) {
            throw new IllegalArgumentException("Dimensiones distintas");
        }
        // Copiamos los valores de esta y vamos sumando los de la otra
        MatrizDispersa r = new MatrizDispersa(filas, columnas);
        r.valores.putAll(valores);
        for (Map.Entry<Long, Double> e : o.valores.entrySet()) {
            double suma = r.valores.getOrDefault(e.getKey(), 0.0) + e.getValue();
            if (suma == 0) {
                r.valores.remove(e.getKey()); // 3 + (-3): la casilla vuelve a ser 0
            } else {
                r.valores.put(e.getKey(), suma);
            }
        }
        return r;
    }

    // MÉTODO PARA MULTIPLICAR POR UN VECTOR
    // Solo recorremos las casillas guardadas: con pocos valores es muchísimo más rápido que filas·columnas
    public double[] multiplicarPorVector(double[] v) {
        if (v.length != columnas) {
            throw new IllegalArgumentException("El vector debe tener " + columnas + " elementos");
        }
        double[] r = new double[filas];
        for (Map.Entry<Long, Double> e : valores.entrySet()) {
            int f = (int) (e.getKey() / columnas); // Recuperamos la fila y la columna desde la clave
            int c = (int) (e.getKey() % columnas);
            r[f] += e.getValue() * v[c];
        }
        return r;
    }

    // MÉTODO PARA TRASPONER
    public MatrizDispersa trasponer() {
        MatrizDispersa t = new MatrizDispersa(columnas, filas);
        for (Map.Entry<Long, Double> e : valores.entrySet()) {
            int f = (int) (e.getKey() / columnas);
            int c = (int) (e.getKey() % columnas);
            t.set(c, f, e.getValue()); // Intercambiamos fila y columna
        }
        return t;
    }
}
