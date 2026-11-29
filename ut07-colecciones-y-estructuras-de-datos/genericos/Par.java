//Autor: JAPR
//Fecha: 29/Nov/2026
//Clase genérica Par.java

package genericos;

import java.util.Objects;

// Dos parámetros de tipo: A y B pueden ser cualquier clase (no primitivos: Integer sí, int no)
public final class Par<A, B> {
    private final A primero;
    private final B segundo;

    public Par(A primero, B segundo) {
        this.primero = primero;
        this.segundo = segundo;
    }

    public A getPrimero() { return primero; }
    public B getSegundo() { return segundo; }

    // Los tipos se intercambian también: de Par<A, B> se pasa a Par<B, A>
    public Par<B, A> invertido() {
        return new Par<>(segundo, primero); // <>: el compilador deduce los tipos (operador diamante)
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Par)) return false;
        Par<?, ?> otro = (Par<?, ?>) o; // <?, ?>: en tiempo de ejecución no se sabe el tipo (borrado de tipos)
        return Objects.equals(primero, otro.primero) && Objects.equals(segundo, otro.segundo);
    }

    @Override
    public int hashCode() {
        return Objects.hash(primero, segundo); // Combina los hashCode de los dos y tolera null
    }

    @Override
    public String toString() {
        return "(" + primero + ", " + segundo + ")";
    }
}
