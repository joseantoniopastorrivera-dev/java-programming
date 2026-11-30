//Autor: JAPR
//Fecha: 30/Nov/2026
//Utilidades Conjuntos.java

package operaciones_conjuntos;

import java.util.Set;
import java.util.TreeSet;

public final class Conjuntos {

    private Conjuntos() { }

    // Cada método empieza copiando a: addAll, retainAll y removeAll modifican el conjunto sobre el que se llaman

    // A ∪ B: todo lo que está en alguno
    public static <T extends Comparable<T>> TreeSet<T> union(Set<T> a, Set<T> b) {
        TreeSet<T> r = new TreeSet<>(a); // Copia de a (TreeSet necesita que T sea Comparable)
        r.addAll(b);
        return r;
    }

    // A ∩ B: lo que está en los dos
    public static <T extends Comparable<T>> TreeSet<T> interseccion(Set<T> a, Set<T> b) {
        TreeSet<T> r = new TreeSet<>(a);
        r.retainAll(b); // retainAll: se queda solo con los que también están en b
        return r;
    }

    // A − B: lo que está en a y no en b
    public static <T extends Comparable<T>> TreeSet<T> diferencia(Set<T> a, Set<T> b) {
        TreeSet<T> r = new TreeSet<>(a);
        r.removeAll(b);
        return r;
    }

    // A △ B: lo que está en uno solo = (A ∪ B) − (A ∩ B)
    public static <T extends Comparable<T>> TreeSet<T> diferenciaSimetrica(Set<T> a, Set<T> b) {
        return diferencia(union(a, b), interseccion(a, b));
    }

    // A ⊆ B: todo lo de a está en b
    public static <T> boolean esSubconjunto(Set<T> a, Set<T> b) {
        return b.containsAll(a);
    }
}
