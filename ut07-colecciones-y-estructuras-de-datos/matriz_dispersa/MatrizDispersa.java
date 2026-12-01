//Autor: JAPR
//Fecha: 01/Dic/2026
//Clase MatrizDispersa.java

package matriz_dispersa;

import java.util.HashMap;
import java.util.Map;

public class MatrizDispersa {
    private final int filas;
    private final int columnas;
    // Solo los valores distintos de 0. Clave: posición en un long (cabe aunque filas·columnas pase de int)
    private final Map<Long, Double> valores = new HashMap<>();

    public MatrizDispersa(int filas, int columnas) {
        if (filas <= 0 || columnas <= 0) {
            throw new IllegalArgumentException("Dimensiones no válidas");
        }
        this.filas = filas;
        this.columnas = columnas;
    }

    private long clave(int f, int c) {
        if (f < 0 || f >= filas || c < 0 || c >= columnas) {
            throw new IndexOutOfBoundsException("(" + f + ", " + c + ") fuera de " + filas + "x" + columnas);
        }
        return (long) f * columnas + c; // El cast a long va antes de multiplicar: si no, desbordaría el int
    }

    public double get(int f, int c) {
        return valores.getOrDefault(clave(f, c), 0.0); // Lo que no está guardado vale 0
    }

    public void set(int f, int c, double v) {
        long k = clave(f, c);
        if (v == 0) {
            valores.remove(k); // Guardar un 0 sería gastar memoria para nada
        } else {
            valores.put(k, v);
        }
    }

    public int noCeros() {
        return valores.size();
    }

    public double densidad() {
        return valores.size() / ((double) filas * columnas);
    }

    public MatrizDispersa sumar(MatrizDispersa o) {
        if (filas != o.filas || columnas != o.columnas) {
            throw new IllegalArgumentException("Dimensiones distintas");
        }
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

    // Solo se recorren las casillas guardadas: con pocos valores es muchísimo más rápido que filas·columnas
    public double[] multiplicarPorVector(double[] v) {
        if (v.length != columnas) {
            throw new IllegalArgumentException("El vector debe tener " + columnas + " elementos");
        }
        double[] r = new double[filas];
        for (Map.Entry<Long, Double> e : valores.entrySet()) {
            int f = (int) (e.getKey() / columnas); // Se recupera la fila y la columna desde la clave
            int c = (int) (e.getKey() % columnas);
            r[f] += e.getValue() * v[c];
        }
        return r;
    }

    public MatrizDispersa trasponer() {
        MatrizDispersa t = new MatrizDispersa(columnas, filas);
        for (Map.Entry<Long, Double> e : valores.entrySet()) {
            int f = (int) (e.getKey() / columnas);
            int c = (int) (e.getKey() % columnas);
            t.set(c, f, e.getValue());
        }
        return t;
    }
}
