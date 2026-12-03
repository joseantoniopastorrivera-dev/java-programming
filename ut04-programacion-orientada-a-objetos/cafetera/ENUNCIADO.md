# Cafetera (UT04)

Clase sencilla con estado que no puede salirse de sus límites.

## Enunciado

1. `Cafetera` con capacidad máxima y cantidad actual (en ml):
   - Constructores: sin parámetros (1000 ml, vacía), con la capacidad (empieza llena) y con
     capacidad y cantidad (si la cantidad supera la capacidad, se queda en la capacidad).
   - `llenar()`, `vaciar()`, `agregarCafe(int ml)` (lo que no cabe se derrama y se devuelve) y
     `servirTaza(int ml)` (si no hay bastante, sirve lo que quede y lo devuelve).
   - Cantidades negativas: `IllegalArgumentException`.
2. `PruebaCafetera` prueba que la cantidad nunca baja de 0 ni pasa de la capacidad.

## Compilar y ejecutar

Desde `ut04-programacion-orientada-a-objetos/`:

```bash
javac cafetera/*.java
java cafetera.PruebaCafetera
```
