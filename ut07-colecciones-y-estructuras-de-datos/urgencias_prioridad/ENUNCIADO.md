# Urgencias de un hospital (UT07, `PriorityQueue`)

En una cola normal se atiende por orden de llegada. En urgencias, primero los más graves y, a igual
gravedad, el que lleva más tiempo esperando. Una `PriorityQueue` con un `Comparator` lo hace sola.

## Enunciado

1. `Paciente`: nombre, nivel de triaje (enum `Triaje` de 1, el más grave, a 5) y orden de llegada.
2. `Urgencias`:
   - `PriorityQueue<Paciente>` ordenada por triaje y después por llegada.
   - `llega(nombre, triaje)` y `atender()`, que saca al siguiente (o lanza `NoSuchElementException`
     si no hay nadie).
   - `siguiente()` sin sacarlo, `enEspera()` y `listaDeEspera()` en el orden real de atención
     (recorrer una `PriorityQueue` con un for **no** da ese orden).
   - Estadísticas de atendidos por nivel en un `EnumMap`.
3. `PruebaUrgencias` simula llegadas y atenciones intercaladas.

## Compilar y ejecutar

Desde `ut07-colecciones-y-estructuras-de-datos/`:

```bash
javac urgencias_prioridad/*.java
java urgencias_prioridad.PruebaUrgencias
```
