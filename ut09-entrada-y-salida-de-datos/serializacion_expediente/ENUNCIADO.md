# Serialización de objetos (UT09)

Guardar objetos enteros en un fichero binario con `ObjectOutputStream` y recuperarlos con
`ObjectInputStream`, en vez de convertirlos a texto a mano como en el CSV.

## Enunciado

1. `Alumno implements Serializable`: nombre, curso y un `Map<String, Double>` de notas por
   módulo. Tiene un campo `transient` (la nota media en caché), que **no** se guarda y se
   vuelve a calcular al leer.
2. `Expediente implements Serializable`: un centro y una `List<Alumno>`. `mejorAlumno()` y
   `mediaDelGrupo()`.
3. `AlmacenExpedientes` con dos métodos `static`:
   - `guardar(Expediente, Path)` y `cargar(Path)`, con `try-with-resources`.
   - `cargar` traduce `ClassNotFoundException` y los ficheros corruptos a una `IOException`
     con un mensaje claro.
4. `PruebaSerializacion` guarda un expediente, lo carga, comprueba que los datos coinciden y que
   el campo `transient` se ha recalculado, y prueba a leer un fichero que no es un objeto.

## Compilar y ejecutar

Desde `ut09-entrada-y-salida-de-datos/`:

```bash
javac serializacion_expediente/*.java
java serializacion_expediente.PruebaSerializacion
```
