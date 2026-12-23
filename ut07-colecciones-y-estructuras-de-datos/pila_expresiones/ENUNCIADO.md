# Pilas: paréntesis y calculadora RPN (UT07)

Dos problemas clásicos de pilas (LIFO: el último en entrar es el primero en salir), resueltos con
`ArrayDeque`, que la documentación de Java recomienda frente a la clase antigua `Stack`.

## Enunciado

1. `ValidadorParentesis.equilibrado(String)`: comprueba que `()`, `[]` y `{}` están bien
   abiertos y cerrados, y en orden. `"{[()]}"` vale; `"([)]"` no. `posicionError(String)`
   devuelve dónde falla, o -1.
2. `CalculadoraRPN.evaluar(String)`: evalúa una expresión en notación polaca inversa, con los
   números y operadores separados por espacios (`"3 4 + 2 *"` = 14).
   - Operadores `+ - * /`. Dividir entre 0 lanza `ArithmeticException`.
   - Si faltan o sobran números, lanza `IllegalArgumentException`.
3. `PruebaPila` prueba los casos correctos y los erróneos de los dos.

## Compilar y ejecutar

Desde `ut07-colecciones-y-estructuras-de-datos/`:

```bash
javac pila_expresiones/*.java
java pila_expresiones.PruebaPila
```
