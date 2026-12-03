# Conversor seguro (UT06)

Leer números desde texto sin que el programa se caiga: `NumberFormatException`, reintentos y valores por defecto.

## Enunciado

1. `Conversor` con métodos estáticos:
   - `aEntero(String texto, int porDefecto)`: quita espacios y devuelve el valor por defecto si el
     texto no es un número.
   - `aDecimal(String texto)`: admite coma o punto decimal y lanza `NumberFormatException` con un
     mensaje claro si no es un número.
   - `sumarLinea(String linea)`: suma los números separados por `;` y cuenta los que se ignoran.
2. `PruebaConversor` lee números por teclado hasta que llegue uno válido entre 1 y 10 (como máximo
   3 intentos), usando `try-catch` dentro de un bucle.

## Compilar y ejecutar

Desde `ut06-manejo-de-excepciones/`:

```bash
javac conversor_seguro/*.java
java conversor_seguro.PruebaConversor
```
