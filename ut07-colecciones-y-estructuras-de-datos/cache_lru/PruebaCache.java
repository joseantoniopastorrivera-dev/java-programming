//Autor: JAPR
//Fecha: 30/Nov/2026
//Clase PruebaCache.java
//Prueba el orden de expulsión de la caché y la usa para memoizar Fibonacci, comparando tiempos.

//Carpeta a la que pertenece
package cache_lru;

//Nombre de la clase
public class PruebaCache {

    // Caché para guardar los Fibonacci ya calculados
    private static final CacheLRU<Integer, Long> memo = new CacheLRU<>(100);

    // Fibonacci recursivo sin caché: recalcula lo mismo muchísimas veces (coste exponencial)
    static long fibLento(int n) {
        return n < 2 ? n : fibLento(n - 1) + fibLento(n - 2);
    }

    // Con caché: calculamos cada valor una vez y lo guardamos (memoización)
    static long fibRapido(int n) {
        if (n < 2) return n;
        Long guardado = memo.obtener(n); // Long y no long: null significa "no está"
        if (guardado != null) {
            return guardado;
        }
        long r = fibRapido(n - 1) + fibRapido(n - 2);
        memo.put(n, r);
        return r;
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {
        int fallos = 0;

        // Probamos el orden de expulsión con capacidad 3
        System.out.println("--- Orden de expulsión (capacidad 3) ---");
        CacheLRU<String, Integer> c = new CacheLRU<>(3);
        c.put("a", 1);
        c.put("b", 2);
        c.put("c", 3);
        System.out.println("Tras a, b, c:       " + c.keySet());
        c.obtener("a");   // "a" pasa a ser la más reciente
        System.out.println("Tras leer a:        " + c.keySet());
        c.put("d", 4);    // Se llena: sale la menos usada, que ahora es "b"
        System.out.println("Tras meter d:       " + c.keySet());
        if (!c.keySet().toString().equals("[c, a, d]")) fallos++; // keySet sale de la menos usada a la más reciente
        System.out.println("¿Sigue b? " + c.containsKey("b") + " | ¿Sigue a? " + c.containsKey("a"));
        c.obtener("x");
        System.out.println("Aciertos: " + c.getAciertos() + " | fallos: " + c.getFallos());
        if (c.getAciertos() != 1 || c.getFallos() != 1) fallos++;

        // Comparamos Fibonacci con y sin caché
        System.out.println("\n--- Memoización de Fibonacci ---");
        long t0 = System.nanoTime();
        long lento = fibLento(35);
        long tLento = System.nanoTime() - t0;
        t0 = System.nanoTime();
        long rapido = fibRapido(35);
        long tRapido = System.nanoTime() - t0;
        System.out.println("fib(35) = " + lento + " / " + rapido + " -> ¿iguales? " + (lento == rapido));
        System.out.printf("Sin caché: %.1f ms | con caché: %.3f ms%n", tLento / 1e6, tRapido / 1e6);
        System.out.println("fib(90) con caché = " + fibRapido(90)); // Sin caché tardaría años
        System.out.println("Entradas en la caché: " + memo.size() + " (máximo 100)");

        // Comprobamos los resultados (los tiempos no, porque cambian en cada ejecución)
        if (lento != 9227465 || rapido != lento) fallos++;
        if (fibRapido(90) != 2880067194370816120L || memo.size() > 100) fallos++;

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
