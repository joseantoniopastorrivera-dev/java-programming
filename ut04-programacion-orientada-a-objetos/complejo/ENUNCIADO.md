# Número complejo (UT04)

Clase inmutable que representa números complejos (a + bi) y opera con ellos.

## Enunciado

1. `Complejo` inmutable con parte real y parte imaginaria (`double`):
   - `sumar`, `restar`, `multiplicar` y `dividir` reciben otro complejo y devuelven uno nuevo.
     Dividir entre 0 lanza `ArithmeticException`.
   - `modulo()`, `conjugado()` y `equals(Object o)` con una tolerancia de 1e-9.
   - `toString()` escribe `3.0 + 2.0i`, `3.0 - 2.0i`, `5.0` o `2.0i` según el caso.
2. `PruebaComplejo` comprueba que i · i = −1 y que (z / w) · w = z.

## Compilar y ejecutar

Desde `ut04-programacion-orientada-a-objetos/`:

```bash
javac complejo/*.java
java complejo.PruebaComplejo
```
