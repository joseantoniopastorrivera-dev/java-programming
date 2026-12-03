# Reproductor multimedia (UT05)

Jerarquía con clase abstracta, `super` en constructores y `toString`, y una lista de reproducción polimórfica.

## Enunciado

1. Clase abstracta `Medio` con título y duración en segundos; `duracionTexto()` la da como `m:ss`
   y el método abstracto `String reproducir()`.
2. `Cancion` (artista), `Podcast` (episodio; al reproducir se salta los primeros 30 s de
   introducción) y `Video` (resolución; si es 4K su duración cuenta el doble de datos).
3. `ListaReproduccion` con un array de hasta 20 medios: `agregar`, `duracionTotal()`,
   `reproducirTodo()` y `contar(Class<?> tipo)` para saber cuántos hay de cada clase.

## Compilar y ejecutar

Desde `ut05-programacion-orientada-a-objetos-avanzada/ejerciciospooavanzada/`:

```bash
javac reproductor_multimedia/*.java
java reproductor_multimedia.PruebaReproductor
```
