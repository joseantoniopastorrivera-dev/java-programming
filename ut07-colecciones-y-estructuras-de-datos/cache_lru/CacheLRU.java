//Autor: JAPR
//Fecha: 30/Nov/2026
//Clase CacheLRU.java
//Caché genérica de tamaño fijo que expulsa la entrada menos usada (LRU), contando aciertos y fallos.

//Carpeta a la que pertenece
package cache_lru;

//Importamos las clases que necesitamos
import java.util.LinkedHashMap;
import java.util.Map;

//Nombre de la clase
// <K, V>: clase genérica, sirve para cualquier tipo de clave y de valor
public class CacheLRU<K, V> extends LinkedHashMap<K, V> {

    // 1.Atributos
    private static final long serialVersionUID = 1L; // LinkedHashMap es Serializable

    private final int capacidad;
    private int aciertos = 0;
    private int fallos = 0;

    // 2.Constructor
    public CacheLRU(int capacidad) {
        // (capacidad inicial, factor de carga, accessOrder). true: ordena por último acceso, no por inserción
        super(16, 0.75f, true);
        if (capacidad <= 0) {
            throw new IllegalArgumentException("La capacidad debe ser positiva");
        }
        this.capacidad = capacidad;
    }

    // 3.Métodos
    // LinkedHashMap lo llama después de cada put. Si devolvemos true, borra la entrada más antigua
    @Override
    protected boolean removeEldestEntry(Map.Entry<K, V> masAntigua) {
        return size() > capacidad;
    }

    // Leemos un valor contando si es acierto o fallo.
    // get() también cuenta como acceso: mueve la entrada al final (la más reciente)
    public V obtener(K clave) {
        V v = get(clave);
        if (v == null) {
            fallos++;
        } else {
            aciertos++;
        }
        return v;
    }

    // 4.Getters
    public int getAciertos() { return aciertos; }
    public int getFallos() { return fallos; }
}
