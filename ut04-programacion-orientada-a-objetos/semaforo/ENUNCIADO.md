# Semáforo (UT04, máquina de estados con enum)

Un objeto cuyo comportamiento depende de su estado, como la `lampara` (encendida/apagada),
pero con más estados y transiciones. Cada estado del `enum` sabe cuál es el siguiente y cuánto dura.

## Enunciado

1. `EstadoSemaforo` (enum): `VERDE` (30 s), `AMBAR` (5 s) y `ROJO` (35 s). Cada constante
   guarda su duración y tiene `siguiente()` (verde → ámbar → rojo → verde). Hay además un estado
   `INTERMITENTE` (ámbar parpadeando, para averías) que no avanza solo.
2. `Semaforo`:
   - Empieza en `ROJO`. `avanzar(int segundos)` hace pasar el tiempo y cambia de estado las
     veces que haga falta (100 segundos pueden ser varios cambios).
   - `averia()` lo pone en `INTERMITENTE` y `reparar()` lo devuelve a `ROJO` con el tiempo a 0.
   - `pulsarBotonPeaton()`: si está en verde y le quedan más de 10 s, recorta el verde a 10 s.
   - Guarda un historial de cambios con el segundo en que ocurrió cada uno.
3. `CrucePeatonal`: dos semáforos coordinados, uno para coches y otro para peatones; el de peatones
   está en verde solo cuando el de coches está en rojo.
4. `PruebaSemaforo` prueba un ciclo completo, el botón, la avería y el cruce.

## Compilar y ejecutar

Desde `ut04-programacion-orientada-a-objetos/`:

```bash
javac semaforo/*.java
java semaforo.PruebaSemaforo
```
