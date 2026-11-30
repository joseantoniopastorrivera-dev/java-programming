# Polinomio (UT04)

Otra clase con operaciones, como `fraccion` o `intervalo`, pero guardando un array de coeficientes.

## Enunciado

1. `Polinomio` inmutable con coeficientes `int`: `coef[i]` es el coeficiente de `x^i`.
   - El constructor copia el array y quita los ceros sobrantes del grado más alto
     (`[1, 2, 0, 0]` es `2x + 1`, de grado 1). El polinomio cero tiene grado 0.
   - `grado()`, `evaluar(double x)` con el método de Horner, `sumar`, `multiplicar` y `derivada()`.
   - `equals`, `hashCode` y `toString` legible: `3x^2 - x + 5`, sin `1x` ni `+ -`.
2. `PruebaPolinomio` comprueba los resultados con cálculos hechos a mano y que la derivada del
   producto cumple la regla `(p·q)' = p'·q + p·q'`.

## Compilar y ejecutar

Desde `ut04-programacion-orientada-a-objetos/`:

```bash
javac polinomio/*.java
java polinomio.PruebaPolinomio
```
