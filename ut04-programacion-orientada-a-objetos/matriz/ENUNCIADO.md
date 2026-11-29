# Matriz (UT04, arrays bidimensionales dentro de una clase)

Junta los arrays de UT02-UT03 con la POO de UT04: una clase que encapsula un `double[][]`.

## Enunciado

1. `Matriz` de `filas × columnas`:
   - Constructor con dimensiones (rellena con ceros) y constructor a partir de un
     `double[][]` (lo copia y comprueba que todas las filas miden lo mismo).
   - `static identidad(int n)`.
   - `get(i, j)` y `set(i, j, valor)` con comprobación de índices.
   - `sumar`, `multiplicar` (filas × columnas; lanza `IllegalArgumentException` si las
     dimensiones no encajan) y `traspuesta()`.
   - `determinante()` para matrices cuadradas, por desarrollo recursivo de la primera fila.
   - `equals` con un margen de 1e-9 y `toString` en filas alineadas.
2. `PruebaMatriz` comprueba, entre otras cosas, que `A × I = A` y que `(A × B)ᵀ = Bᵀ × Aᵀ`.

## Compilar y ejecutar

Desde `ut04-programacion-orientada-a-objetos/`:

```bash
javac matriz/*.java
java matriz.PruebaMatriz
```
