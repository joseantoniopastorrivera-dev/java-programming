# Historial del navegador (UT07)

Dos pilas (`Deque`) para los botones Atrás y Adelante de un navegador.

## Enunciado

1. `Navegador` con la página actual y dos `Deque<String>` (atrás y adelante):
   - `visitar(String url)`: la actual pasa a la pila de atrás y se vacía la de adelante.
   - `atras()` y `adelante()` mueven la actual entre las pilas y devuelven `false` si no se puede.
   - `historial()` devuelve las páginas de atrás, de la más antigua a la más reciente.
   - Guarda como mucho 5 páginas atrás: al pasar, se olvida la más antigua.
2. `PruebaNavegador` reproduce una sesión de navegación y comprueba cada paso.

## Compilar y ejecutar

Desde `ut07-colecciones-y-estructuras-de-datos/`:

```bash
javac historial_navegador/*.java
java historial_navegador.PruebaNavegador
```
