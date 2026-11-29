//Autor: JAPR
//Fecha: 29/Nov/2026
//Métodos genéricos UtilGenericos.java

package genericos;

import java.util.Comparator;
import java.util.List;

public final class UtilGenericos {

    private UtilGenericos() { }

    // <T extends Comparable<T>>: T puede ser cualquier tipo que sepa compararse consigo mismo
    public static <T extends Comparable<T>> T maximo(List<T> lista) {
        if (lista.isEmpty()) {
            throw new IllegalArgumentException("La lista está vacía");
        }
        T mayor = lista.get(0);
        for (T x : lista) {
            if (x.compareTo(mayor) > 0) { // Gracias al "extends Comparable", T tiene compareTo
                mayor = x;
            }
        }
        return mayor;
    }

    // <T> delante del tipo de retorno: declara el tipo genérico del método
    public static <T> void intercambiar(T[] v, int i, int j) {
        T aux = v[i];
        v[i] = v[j];
        v[j] = aux;
    }

    // ? extends Number: vale List<Integer>, List<Double>… List<Number> sola no admitiría List<Integer>
    public static double sumar(List<? extends Number> numeros) {
        double total = 0;
        for (Number n : numeros) { // Se puede leer como Number, pero no añadir elementos
            total += n.doubleValue();
        }
        return total;
    }

    // El orden lo decide el Comparator que se pasa: sirve para tipos que no son Comparable
    public static <T> Par<T, T> minMax(List<T> lista, Comparator<T> cmp) {
        if (lista.isEmpty()) {
            throw new IllegalArgumentException("La lista está vacía");
        }
        T min = lista.get(0);
        T max = lista.get(0);
        for (T x : lista) {
            if (cmp.compare(x, min) < 0) min = x;
            if (cmp.compare(x, max) > 0) max = x;
        }
        return new Par<>(min, max);
    }
}
