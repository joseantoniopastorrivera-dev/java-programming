//Autor: JAPR
//Fecha: 29/Nov/2026
//Clase Par.java
//Clase genérica que guarda dos valores de cualquier tipo, con equals y hashCode para usarla como clave.

//Carpeta a la que pertenece
package genericos;

//Importamos Objects
import java.util.Objects;

//Nombre de la clase
// Dos parámetros de tipo: A y B pueden ser cualquier clase (no primitivos: Integer sí, int no)
public final class Par<A, B> {

    // 1.Atributos
    private final A primero;
    private final B segundo;

    // 2.Constructor
    public Par(A primero, B segundo) {
        this.primero = primero;
        this.segundo = segundo;
    }

    // 3.Getters
    public A getPrimero() { return primero; }
    public B getSegundo() { return segundo; }

    // 4.Métodos
    // Damos la vuelta al par. Los tipos se intercambian también: de Par<A, B> pasamos a Par<B, A>
    public Par<B, A> invertido() {
        return new Par<>(segundo, primero); // <>: el compilador deduce los tipos (operador diamante)
    }

    // 5.equals, hashCode y toString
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
