# Matrícula de alumnos (UT07)

Mapa de asignaturas a conjuntos de alumnos, con `equals` y `hashCode` para detectar duplicados.

## Enunciado

1. `Alumno` con DNI y nombre:
   - El DNI tiene 8 cifras y una letra (`IllegalArgumentException` si no) y se guarda en mayúsculas.
   - `equals` y `hashCode` usan solo el DNI: dos alumnos con el mismo DNI son el mismo.
2. `Matricula` con un `Map<String, Set<Alumno>>` (asignaturas ordenadas, alumnos en orden de matrícula):
   - `matricular` devuelve `false` si el alumno ya estaba; `darDeBaja` quita la asignatura si se queda vacía.
   - `asignaturasDe(alumno)` devuelve sus asignaturas ordenadas.
   - `enLasDos(a, b)` devuelve los alumnos matriculados en ambas sin modificar los conjuntos originales.
3. `PruebaMatricula` comprueba la igualdad, los duplicados, las consultas y las bajas.

## Compilar y ejecutar

Desde `ut07-colecciones-y-estructuras-de-datos/`:

```bash
javac matricula_alumnos/*.java
java matricula_alumnos.PruebaMatricula
```
