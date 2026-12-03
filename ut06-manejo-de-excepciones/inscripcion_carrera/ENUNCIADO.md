# Inscripción a una carrera (UT06)

Excepciones propias comprobadas (`checked`) con una jerarquía, `throws` y varios `catch`.

## Enunciado

1. `InscripcionException` (hereda de `Exception`) y dos hijas: `EdadNoPermitidaException`, que
   guarda la edad y la mínima exigida, y `DorsalOcupadoException`, que guarda el dorsal.
2. `Carrera` con nombre, edad mínima y hasta 500 dorsales:
   `inscribir(String nombre, int edad, int dorsal) throws InscripcionException` comprueba el nombre
   (no vacío: `IllegalArgumentException`, que no es comprobada), la edad, que el dorsal esté entre
   1 y 500 y que no esté ocupado.
3. `PruebaInscripcion` intenta varias inscripciones y trata cada error en un `catch` distinto,
   del más concreto al más general.

## Compilar y ejecutar

Desde `ut06-manejo-de-excepciones/`:

```bash
javac inscripcion_carrera/*.java
java inscripcion_carrera.PruebaInscripcion
```
