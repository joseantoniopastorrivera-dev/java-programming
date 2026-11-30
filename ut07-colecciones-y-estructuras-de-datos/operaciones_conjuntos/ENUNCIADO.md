# Operaciones con conjuntos (UT07, `Set`)

Unión, intersección y diferencia con `HashSet` y `TreeSet`, usando los métodos de `Collection`
(`addAll`, `retainAll`, `removeAll`) sin modificar los conjuntos de partida.

## Enunciado

1. `Conjuntos`, con métodos `static` genéricos que devuelven un `TreeSet` nuevo (ordenado):
   `union`, `interseccion`, `diferencia`, `diferenciaSimetrica` y `esSubconjunto`.
2. Un caso práctico con los módulos que cursan dos alumnos:
   - Los que tienen en común, los que solo cursa uno y todos los que cursan entre los dos.
   - Qué alumnos de una clase no han entregado una práctica (alumnos menos entregas).
3. `PruebaConjuntos` comprueba propiedades conocidas, como |A ∪ B| = |A| + |B| − |A ∩ B|, y que
   los conjuntos originales no cambian.

## Compilar y ejecutar

Desde `ut07-colecciones-y-estructuras-de-datos/`:

```bash
javac operaciones_conjuntos/*.java
java operaciones_conjuntos.PruebaConjuntos
```
