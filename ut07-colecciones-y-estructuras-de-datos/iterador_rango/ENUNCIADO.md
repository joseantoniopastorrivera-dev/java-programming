# Rango iterable (UT07, `Iterable` e `Iterator`)

Una clase propia que se puede recorrer con un for-each sin guardar los números en ninguna lista:
el iterador los va calculando (como `range` en Python).

## Enunciado

1. `Rango implements Iterable<Integer>`:
   - `Rango(desde, hasta)` con paso 1 y `Rango(desde, hasta, paso)`. `hasta` no se incluye.
   - Admite paso negativo para contar hacia atrás. Con paso 0: `IllegalArgumentException`.
   - `iterator()` devuelve un iterador (clase anónima) que no reserva memoria para los valores.
   - `tamanio()` calculado sin recorrer, `contiene(int)` y `suma()`.
2. `PruebaRango` lo recorre con for-each, comprueba que `tamanio()` coincide con los valores
   recorridos en muchos casos (también rangos vacíos y pasos negativos) y recorre un rango de cien
   millones de números sin quedarse sin memoria.

## Compilar y ejecutar

Desde `ut07-colecciones-y-estructuras-de-datos/`:

```bash
javac iterador_rango/*.java
java iterador_rango.PruebaRango
```
