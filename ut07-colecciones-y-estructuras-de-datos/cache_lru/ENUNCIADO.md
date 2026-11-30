# Caché LRU (UT07, `LinkedHashMap`)

Una caché de tamaño fijo que, cuando se llena, expulsa el elemento usado hace más tiempo
(*Least Recently Used*). `LinkedHashMap` lo permite casi sin código: puede ordenar sus entradas
por orden de acceso y tiene un método que se puede redefinir para borrar la más antigua.

## Enunciado

1. `CacheLRU<K, V>` extiende `LinkedHashMap<K, V>`:
   - El constructor recibe la capacidad y crea el mapa en modo «orden de acceso».
   - Redefine `removeEldestEntry` para expulsar la entrada más antigua al superar la capacidad.
   - Cuenta los aciertos y fallos de `obtener(K)`.
2. `PruebaCache` comprueba el orden de expulsión y usa la caché para guardar resultados de un
   cálculo lento (Fibonacci recursivo), comparando el tiempo con y sin caché.

## Compilar y ejecutar

Desde `ut07-colecciones-y-estructuras-de-datos/`:

```bash
javac cache_lru/*.java
java cache_lru.PruebaCache
```
