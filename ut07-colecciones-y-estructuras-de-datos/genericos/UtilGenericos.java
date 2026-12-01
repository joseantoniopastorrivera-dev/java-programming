//Autor: JAPR
//Fecha: 29/Nov/2026
//Clase UtilGenericos.java
//Métodos genéricos de utilidad: máximo de una lista, intercambiar, sumar números y mínimo y máximo con Comparator.

//Carpeta a la que pertenece
package genericos;

//Importamos las clases que necesitamos
import java.util.Comparator;
import java.util.List;

//Nombre de la clase
public final class UtilGenericos {

    // 1.Constructor
    private UtilGenericos() { } // Lo hacemos privado porque solo tiene métodos static

    // 2.Métodos
    // MÉTODO DEL MÁXIMO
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

    // MÉTODO PARA INTERCAMBIAR
    // <T> delante del tipo de retorno declara el tipo genérico del método
    public static <T> void intercambiar(T[] v, int i, int j) {
        T aux = v[i];
        v[i] = v[j];
        v[j] = aux;
    }

    // MÉTODO PARA SUMAR
    // ? extends Number: vale List<Integer>, List<Double>… List<Number> sola no admitiría List<Integer>
    public static double sumar(List<? extends Number> numeros) {
        double total = 0;
        for (Number n : numeros) { // Podemos leer como Number, pero no añadir elementos
            total += n.doubleValue();
        }
        return total;
    }

    // MÉTODO DEL MÍNIMO Y MÁXIMO
    // El orden lo decide el Comparator que nos pasan: sirve para tipos que no son Comparable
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
        return new Par<>(min, max); // Devolvemos los dos a la vez en un Par
    }
}
