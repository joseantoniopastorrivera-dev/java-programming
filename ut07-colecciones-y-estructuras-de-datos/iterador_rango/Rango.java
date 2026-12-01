//Autor: JAPR
//Fecha: 01/Dic/2026
//Clase Rango.java (Iterable sin guardar los valores)

package iterador_rango;

import java.util.Iterator;
import java.util.NoSuchElementException;

public final class Rango implements Iterable<Integer> {
    private final int desde;
    private final int hasta; // No incluido
    private final int paso;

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

    // Número de valores sin recorrer: división redondeando hacia arriba. long evita desbordar en rangos grandes
    public long tamanio() {
        long distancia = (long) hasta - desde;
        if (paso > 0 ? distancia <= 0 : distancia >= 0) {
            return 0; // Rango vacío: va en sentido contrario al paso
        }
        return (Math.abs(distancia) + Math.abs(paso) - 1) / Math.abs(paso);
    }

    public boolean contiene(int x) {
        boolean dentro = paso > 0 ? (x >= desde && x < hasta) : (x <= desde && x > hasta);
        return dentro && ((long) x - desde) % paso == 0; // Tiene que caer en uno de los saltos
    }

    public long suma() {
        long s = 0;
        for (int x : this) { // Usa el propio iterador (unboxing de Integer a int)
            s += x;
        }
        return s;
    }

    @Override
    public Iterator<Integer> iterator() {
        // Clase anónima: se define e instancia a la vez. Solo guarda el valor actual, no la lista
        return new Iterator<Integer>() {
            private long actual = desde; // long: el último paso podría pasarse del máximo de int

            @Override
            public boolean hasNext() {
                return paso > 0 ? actual < hasta : actual > hasta;
            }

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

    @Override
    public String toString() {
        return "Rango(" + desde + ", " + hasta + ", " + paso + ")";
    }
}
