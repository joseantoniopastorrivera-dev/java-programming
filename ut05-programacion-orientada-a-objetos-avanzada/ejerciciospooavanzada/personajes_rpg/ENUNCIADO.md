# Personajes de rol (UT05)

Clase abstracta con subclases que redefinen el ataque, y una interfaz que solo algunas implementan.

## Enunciado

1. Clase abstracta `Personaje` con nombre, vida (máximo 100) y método abstracto `int atacar()`.
   `recibirDanio(int)` no deja la vida por debajo de 0 y `estaVivo()` dice si le queda vida.
2. Interfaz `Sanador` con `void curar(Personaje p)`.
3. `Guerrero` (ataque fijo de 15), `Mago` (25, pero gasta 10 de maná; sin maná ataca con 5) y
   `Clerigo` (ataque de 8, implementa `Sanador` y cura 20 sin pasar de 100).
4. `Combate` enfrenta a dos equipos por turnos hasta que uno se queda sin personajes vivos. En su
   turno, el clérigo cura al compañero con menos vida si está por debajo de 50 (usa `instanceof`).

## Compilar y ejecutar

Desde `ut05-programacion-orientada-a-objetos-avanzada/ejerciciospooavanzada/`:

```bash
javac personajes_rpg/*.java
java personajes_rpg.Combate
```
