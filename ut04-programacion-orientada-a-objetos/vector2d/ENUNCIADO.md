# Vector en el plano (UT04)

Vector de dos dimensiones como los que usan los videojuegos para posiciones y velocidades.

## Enunciado

1. `Vector2D` inmutable con `x` e `y` (`double`) y una constante `CERO`:
   - `sumar`, `restar`, `escalar(double k)`, `productoEscalar`, `longitud()` y
     `normalizado()` (longitud 1; el vector cero lanza `ArithmeticException`).
   - `anguloCon(Vector2D otro)` en grados y `distanciaA(Vector2D otro)`.
   - Método estático `desdeAngulo(double grados)` que crea un vector unitario.
2. `PruebaVector2D` mueve un personaje hacia un objetivo con velocidad constante hasta llegar.

## Compilar y ejecutar

Desde `ut04-programacion-orientada-a-objetos/`:

```bash
javac vector2d/*.java
java vector2d.PruebaVector2D
```
