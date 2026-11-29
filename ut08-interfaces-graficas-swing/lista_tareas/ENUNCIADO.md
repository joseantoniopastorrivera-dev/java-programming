# Lista de tareas (UT08, Swing con JList y modelo)

Segunda ampliación de los ejercicios Swing: una ventana con una lista que cambia en tiempo de
ejecución. Se usa un `DefaultListModel`: la `JList` se repinta sola cuando cambia su modelo.

## Enunciado

1. `Tarea`: texto, prioridad (`ALTA`, `MEDIA`, `BAJA`, en un enum interno) y si está hecha.
   El texto no puede estar vacío.
2. `GestorTareas` (sin Swing): añadir, marcar como hecha, borrar las hechas y contar las
   pendientes. Mantiene la lista ordenada por prioridad y, dentro de la misma prioridad, por
   orden de llegada.
3. `VentanaTareas` (`JFrame` con `BorderLayout`):
   - Arriba: un campo de texto, un `JComboBox` de prioridad y el botón «Añadir».
   - En el centro: la `JList` dentro de un `JScrollPane`.
   - Abajo: los botones «Hecha» y «Borrar hechas» y una etiqueta con las pendientes.
   - «Hecha» sin nada seleccionado muestra un aviso.
4. `PruebaTareas` prueba la lógica. `MainTareas` abre la ventana.

## Compilar y ejecutar

Desde `ut08-interfaces-graficas-swing/`:

```bash
javac lista_tareas/*.java
java lista_tareas.PruebaTareas
java lista_tareas.MainTareas
```
