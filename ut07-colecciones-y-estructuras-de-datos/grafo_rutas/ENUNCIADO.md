# Grafo de rutas (UT07, mapas de listas y colas)

Un grafo no dirigido de ciudades guardado como lista de adyacencia
(`Map<String, Set<String>>`). Con una cola (`ArrayDeque`) se hace un recorrido en anchura (BFS)
para encontrar el camino con menos tramos entre dos ciudades.

## Enunciado

1. `Grafo`:
   - `anadirConexion(a, b)` en los dos sentidos. No admite conexiones de una ciudad consigo misma.
   - `vecinas(ciudad)` ordenadas.
   - `caminoMasCorto(origen, destino)`: BFS guardando de dónde se llegó a cada ciudad
     (`Map<String, String>`) para reconstruir el camino. Lista vacía si no hay camino.
   - `alcanzables(origen)`: todas las ciudades a las que se puede llegar.
   - `componentes()`: grupos de ciudades conectadas entre sí.
2. `PruebaGrafo` monta un mapa con dos zonas sin conexión y prueba todos los métodos.

## Compilar y ejecutar

Desde `ut07-colecciones-y-estructuras-de-datos/`:

```bash
javac grafo_rutas/*.java
java grafo_rutas.PruebaGrafo
```
