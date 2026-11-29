# Genéricos (UT07)

Las colecciones de Java son genéricas (`ArrayList<String>`). Aquí se escriben clases y métodos
genéricos propios para ver cómo funcionan por dentro.

## Enunciado

1. `Par<A, B>`: una pareja inmutable de dos valores de tipos distintos, con `getPrimero`,
   `getSegundo`, `invertido()` (devuelve un `Par<B, A>`), `equals`, `hashCode` y `toString`.
2. `UtilGenericos`, con métodos `static` genéricos:
   - `<T extends Comparable<T>> T maximo(List<T>)`: el mayor de una lista. El tipo tiene que
     saber compararse (*bounded type*).
   - `<T> void intercambiar(T[] v, int i, int j)`.
   - `double sumar(List<? extends Number>)`: suma una lista de `Integer`, `Double`… (comodín).
   - `<T> Par<T, T> minMax(List<T>, Comparator<T>)`.
3. `PruebaGenericos` los usa con `String`, `Integer`, `Double` y una clase propia.

## Compilar y ejecutar

Desde `ut07-colecciones-y-estructuras-de-datos/`:

```bash
javac genericos/*.java
java genericos.PruebaGenericos
```
