# Lista enlazada propia (UT07, ampliación de `reto_listas_linked` y `reto_iterador`)

En los retos se usaba `LinkedList` y su `Iterator`. Aquí se programa una lista enlazada desde
cero para entender qué hay por dentro: nodos que apuntan al siguiente.

## Enunciado

1. `Nodo<T>`: un dato de tipo genérico `T` y la referencia al siguiente nodo.
2. `ListaEnlazada<T>`, que implementa `Iterable<T>` para poder recorrerla con un for-each:
   - `anadirAlFinal`, `anadirAlPrincipio`, `get(int)`, `eliminar(int)` y `tamanio()`.
   - `contiene(T)` usando `equals`.
   - `invertir()`, que da la vuelta a la lista cambiando los enlaces, sin crear nodos nuevos.
   - `iterator()` devuelve un `Iterator<T>` propio (clase interna).
   - `toString()` con el formato `[a, b, c]`.
   - Índices fuera de rango: `IndexOutOfBoundsException`.
3. `PruebaListaEnlazada` compara su comportamiento con el de `java.util.LinkedList`.

## Compilar y ejecutar

Desde `ut07-colecciones-y-estructuras-de-datos/`:

```bash
javac lista_enlazada_propia/*.java
java lista_enlazada_propia.PruebaListaEnlazada
```
