# Simulacro 4: liga de fútbol (UT11)

Cuarto simulacro integral: equipos, partidos y una clasificación que se ordena con varios
criterios de desempate.

## Enunciado

1. `Equipo`: nombre, puntos, partidos jugados, ganados, empatados, perdidos y goles a favor y en
   contra. `registrar(golesFavor, golesContra)` actualiza todo (3 puntos por victoria y 1 por empate).
   `diferenciaGoles()`.
2. `PartidoException` (comprobada): partido imposible (un equipo contra sí mismo, goles negativos,
   equipo que no está en la liga, partido repetido o equipo que ya juega en esa jornada).
3. `Partido`: jornada, local, visitante y goles de cada uno. `resultado()` da `"1"`, `"X"` o `"2"`.
4. `Liga`:
   - `LinkedHashMap<String, Equipo>` y `List<Partido>`.
   - `jugar(jornada, local, visitante, gl, gv)`: valida y actualiza los dos equipos. No admite el
     mismo partido (mismo local y visitante) dos veces.
   - `clasificacion()`: por puntos, después diferencia de goles, después goles a favor y por
     último por nombre, con `Comparator.comparing…thenComparing`.
   - `maximoGoleador()` (el equipo con más goles), `partidosDe(equipo)` y `jornada(n)`.
   - `tabla()` con la clasificación alineada en columnas.
5. `PruebaLiga` juega varias jornadas con un empate a puntos que se decide por la diferencia de goles.

## Compilar y ejecutar

Desde esta carpeta (`04-simulacro-liga-futbol/`):

```bash
javac liga_futbol/*.java
java liga_futbol.PruebaLiga
```
