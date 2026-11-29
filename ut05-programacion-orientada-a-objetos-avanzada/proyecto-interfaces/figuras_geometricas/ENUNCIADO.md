# Figuras geométricas (UT05, ampliación de `proyecto-interfaces`)

Ejercicio clásico de clases abstractas y polimorfismo, como complemento a los ejercicios
de [`interfaces`](../interfaces/): un array de figuras distintas que se tratan todas igual.

## Enunciado

1. `Figura` abstracta, que implementa `Comparable<Figura>` (orden por área):
   - `abstract double area()` y `abstract double perimetro()`.
   - `escalar(double factor)` abstracto: agranda o encoge la figura (factor > 0).
   - `toString` común con el nombre de la clase, el área y el perímetro.
2. Hijas, todas con validación de sus medidas:
   - `Circulo` (radio).
   - `Rectangulo` (base y altura) con `esCuadrado()`.
   - `Triangulo` (tres lados): comprueba la desigualdad triangular, calcula el área con la
     fórmula de Herón y dice si es equilátero, isósceles o escaleno.
3. `PruebaFiguras`: un array de `Figura` con varias de cada tipo; las ordena, suma las áreas,
   busca la de mayor perímetro y comprueba que escalar ×2 multiplica el área por 4.

## Compilar y ejecutar

Desde `ut05-programacion-orientada-a-objetos-avanzada/proyecto-interfaces/`:

```bash
javac figuras_geometricas/*.java
java figuras_geometricas.PruebaFiguras
```
