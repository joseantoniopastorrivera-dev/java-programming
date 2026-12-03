# Ranking de jugadores (UT07)

Mapas ordenados (`TreeMap`) y ordenación de listas con `Comparator`.

## Enunciado

1. `Ranking` guarda los puntos de cada jugador en un `Map<String, Integer>`:
   - `sumarPuntos(String jugador, int puntos)` acumula (usa `getOrDefault` o `merge`).
   - `alfabetico()` devuelve un `TreeMap` con los jugadores ordenados por nombre.
   - `top(int n)` devuelve los n mejores ordenados por puntos de mayor a menor y, si empatan,
     por nombre.
   - `posicion(String jugador)` devuelve el puesto (1 = primero) o -1 si no existe.
2. `PruebaRanking` reparte los puntos de varias partidas y muestra la clasificación.

## Compilar y ejecutar

Desde `ut07-colecciones-y-estructuras-de-datos/`:

```bash
javac ranking_jugadores/*.java
java ranking_jugadores.PruebaRanking
```
