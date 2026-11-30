# Zoo (UT05, herencia e interfaces múltiples)

En Java una clase hereda de **una** sola clase, pero puede implementar **varias** interfaces.
El zoo es el ejemplo clásico: todos son animales, pero unos vuelan, otros nadan y otros las dos cosas.

## Enunciado

1. `Animal` abstracta: nombre, edad y `abstract String sonido()`. `comer(int gramos)` suma la
   comida del día; `racionDiaria()` es abstracta y `pasaHambre()` dice si ha comido menos que su ración.
2. Interfaces:
   - `Volador`: `int altitudMaxima()` y un método `default` `volar()` que describe el vuelo.
   - `Nadador`: `int profundidadMaxima()` y un `default` `nadar()`.
3. Animales:
   - `Aguila` (es `Volador`), `Pinguino` (es `Nadador`) y `Pato` (es `Volador` y `Nadador`).
   - `Leon` (ni vuela ni nada).
4. `Zoo`:
   - `ArrayList<Animal>`, `voladores()` y `nadadores()` usando `instanceof` con las interfaces.
   - `hambrientos()`, `dar de comer` a todos su ración y `concierto()`, que hace sonar a todos (polimorfismo).
   - `masAlto()`, el volador que más alto llega.
5. `PruebaZoo` lo prueba todo.

## Compilar y ejecutar

Desde `ut05-programacion-orientada-a-objetos-avanzada/proyecto-interfaces/`:

```bash
javac zoo/*.java
java zoo.PruebaZoo
```
