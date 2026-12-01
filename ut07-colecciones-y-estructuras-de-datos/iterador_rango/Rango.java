//Autor: JAPR
//Fecha: 01/Dic/2026
//Clase Rango.java
//Rango de enteros que se puede recorrer con for-each sin guardar los valores (Iterable).

//Carpeta a la que pertenece
package iterador_rango;

//Importamos las clases que necesitamos
import java.util.Iterator;
import java.util.NoSuchElementException;

//Nombre de la clase
public final class Rango implements Iterable<Integer> {

    // 1.Atributos
    private final int desde;
    private final int hasta; // No incluido
    private final int paso;

    // 2.Constructores
    // Sin paso: de uno en uno
    public Rango(int desde, int hasta) {
        this(desde, hasta, 1);
    }

    public Rango(int desde, int hasta, int paso) {
        if (paso == 0) {
            throw new IllegalArgumentException("El paso no puede ser 0: el bucle no acabaría nunca");
        }
        this.desde = desde;
        this.hasta = hasta;
        this.paso = paso;
    }

    // 3.Métodos
    // Calculamos el número de valores sin recorrer: división redondeando hacia arriba. long evita desbordar en rangos grandes
    public long tamanio() {
        long distancia = (long) hasta - desde;
        if (paso > 0 ? distancia <= 0 : distancia >= 0) {
            return 0; // Rango vacío: va en sentido contrario al paso
        }
        return (Math.abs(distancia) + Math.abs(paso) - 1) / Math.abs(paso);
    }

    // Comprobamos si un número está en el rango
    public boolean contiene(int x) {
        boolean dentro = paso > 0 ? (x >= desde && x < hasta) : (x <= desde && x > hasta);
        return dentro && ((long) x - desde) % paso == 0; // Tiene que caer en uno de los saltos
    }

    // Sumamos todos los valores
    public long suma() {
        long s = 0;
        for (int x : this) { // Usamos el propio iterador (unboxing de Integer a int)
            s += x;
        }
        return s;
    }

    // MÉTODO DEL ITERADOR
    @Override
    public Iterator<Integer> iterator() {
        // Clase anónima: se define y se crea a la vez. Solo guarda el valor actual, no la lista
        return new Iterator<Integer>() {
            private long actual = desde; // long: el último paso podría pasarse del máximo de int

            // ¿Quedan valores?
            @Override
            public boolean hasNext() {
                return paso > 0 ? actual < hasta : actual > hasta;
            }

            // Devolvemos el valor actual y avanzamos
            @Override
            public Integer next() {
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                int valor = (int) actual;
                actual += paso;
                return valor;
            }
        };
    }

    // 4.toString
    @Override
    public String toString() {
        return "Rango(" + desde + ", " + hasta + ", " + paso + ")";
    }
}
