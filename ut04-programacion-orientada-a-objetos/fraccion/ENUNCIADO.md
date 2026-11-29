# Fracción (UT04)

Clase clásica de los boletines de POO, en la línea de `intervalo`: un objeto con sus
operaciones, constructores que validan y métodos que devuelven objetos nuevos.

## Enunciado

1. `Fraccion` inmutable, con numerador y denominador `int`:
   - El denominador no puede ser 0 (`ArithmeticException`).
   - Se guarda siempre simplificada (máximo común divisor, algoritmo de Euclides) y con el signo
     en el numerador: `new Fraccion(2, -4)` queda `-1/2`.
   - Constructor con un solo entero: `new Fraccion(3)` es `3/1`.
   - `sumar`, `restar`, `multiplicar`, `dividir` e `inversa`.
   - `valorDecimal()`, `equals`, `hashCode`, `compareTo` (implementa `Comparable`) y `toString`
     (`3` si el denominador es 1; `3/4` en otro caso).
   - `static Fraccion parse(String)`, que lee `"3/4"` o `"5"`.
2. `PruebaFraccion` comprueba las operaciones con resultados conocidos.

## Compilar y ejecutar

Desde `ut04-programacion-orientada-a-objetos/`:

```bash
javac fraccion/*.java
java fraccion.PruebaFraccion
```
