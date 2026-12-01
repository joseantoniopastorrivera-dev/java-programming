# Matriz dispersa (UT07, mapas como estructura de datos)

Una matriz enorme casi llena de ceros (100.000 × 100.000) no cabe en un `double[][]`: ocuparía
unos 80 GB. Si solo se guardan las casillas distintas de cero en un `HashMap`, ocupa lo que ocupen
esos valores.

## Enunciado

1. `MatrizDispersa`:
   - Dimensiones fijas. La clave del mapa es la posición convertida en un único `long`
     (`fila * columnas + columna`).
   - `get(f, c)` devuelve 0 si no está guardada; `set(f, c, v)` borra la entrada si `v` es 0.
   - `noCeros()`, `densidad()`, `sumar(MatrizDispersa)` y `multiplicarPorVector(double[])`
     recorriendo solo los valores guardados.
   - `trasponer()`.
2. `PruebaDispersa` crea una matriz de 100.000 × 100.000 con unos pocos valores, comprueba las
   operaciones con una matriz pequeña normal (`double[][]`) y muestra la memoria que se ahorra.

## Compilar y ejecutar

Desde `ut07-colecciones-y-estructuras-de-datos/`:

```bash
javac matriz_dispersa/*.java
java matriz_dispersa.PruebaDispersa
```
