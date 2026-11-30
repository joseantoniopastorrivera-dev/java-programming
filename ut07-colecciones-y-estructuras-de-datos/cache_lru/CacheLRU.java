//Autor: JAPR
//Fecha: 30/Nov/2026
//Clase genérica CacheLRU.java

package cache_lru;

import java.util.LinkedHashMap;
import java.util.Map;

public class CacheLRU<K, V> extends LinkedHashMap<K, V> {
    private static final long serialVersionUID = 1L; // LinkedHashMap es Serializable

    private final int capacidad;
    private int aciertos = 0;
    private int fallos = 0;

    public CacheLRU(int capacidad) {
        // (capacidad inicial, factor de carga, accessOrder). true: ordena por último acceso, no por inserción
        super(16, 0.75f, true);
        if (capacidad <= 0) {
            throw new IllegalArgumentException("La capacidad debe ser positiva");
        }
        this.capacidad = capacidad;
    }

    // LinkedHashMap lo llama después de cada put. Si devuelve true, borra la entrada más antigua
    @Override
    protected boolean removeEldestEntry(Map.Entry<K, V> masAntigua) {
        return size() > capacidad;
    }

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

    public int getAciertos() { return aciertos; }
    public int getFallos() { return fallos; }
}
