# Geometría plana (UT04, objetos que usan otros objetos)

Puntos y segmentos en el plano: un `Segmento` se construye con dos `Punto` y sus métodos
reutilizan los de `Punto`.

## Enunciado

1. `Punto` inmutable (x, y `double`):
   - `distancia(Punto)`, `puntoMedio(Punto)`, `trasladar(dx, dy)` (devuelve uno nuevo) y
     `rotar(grados)` alrededor del origen.
   - `equals` con un margen de 1e-9 y `toString` con dos decimales.
2. `Segmento` (dos puntos distintos):
   - `longitud()`, `pendiente()` (`Double.POSITIVE_INFINITY` si es vertical), `contiene(Punto)`.
   - `seCortaCon(Segmento)` y `interseccion(Segmento)`, que devuelve el punto de corte o `null`
     si no se cortan o son paralelos.
3. `PruebaGeometria` comprueba los cálculos con casos conocidos (triángulo 3-4-5, rotaciones de 90°,
   segmentos que se cruzan, paralelos y que se tocan en un extremo).

## Compilar y ejecutar

Desde `ut04-programacion-orientada-a-objetos/`:

```bash
javac geometria_plana/*.java
java geometria_plana.PruebaGeometria
```
