# Anagramas agrupados (UT07)

Un mapa cuya clave se calcula a partir de la palabra y cuyo valor es una lista.

## Enunciado

1. `AgrupadorAnagramas` con un método `agrupar(List<String> palabras)` que devuelve un
   `Map<String, List<String>>`: la clave es la palabra con sus letras ordenadas (sin tildes y en
   minúsculas), así todos los anagramas comparten clave. Usa `computeIfAbsent`.
2. `soloGrupos(int minimo)` se queda con los grupos de al menos ese tamaño, ordenados de mayor a menor.
3. `PruebaAnagramas` agrupa una lista de palabras y muestra los grupos.

## Compilar y ejecutar

Desde `ut07-colecciones-y-estructuras-de-datos/`:

```bash
javac anagramas_agrupados/*.java
java anagramas_agrupados.PruebaAnagramas
```
