# Ascensor (UT04)

Un ascensor que atiende llamadas en orden y lleva la cuenta de lo que recorre.

## Enunciado

1. `Ascensor` con planta mínima, planta máxima (puede haber sótanos) y planta actual (empieza en 0):
   - `llamar(int planta)` guarda la llamada en una cola (array de 10 posiciones). Si la planta no
     existe o la cola está llena, devuelve `false`.
   - `atenderSiguiente()` va a la primera planta de la cola, la quita, suma las plantas recorridas
     y devuelve la planta. Si no hay llamadas, devuelve la planta actual.
   - `atenderTodas()` atiende la cola entera y devuelve el recorrido en texto (`0 -> 5 -> -1`).
   - `getPlantasRecorridas()` devuelve el total acumulado.
2. `PruebaAscensor` comprueba el recorrido, las plantas inexistentes y la cola llena.

## Compilar y ejecutar

Desde `ut04-programacion-orientada-a-objetos/`:

```bash
javac ascensor/*.java
java ascensor.PruebaAscensor
```
