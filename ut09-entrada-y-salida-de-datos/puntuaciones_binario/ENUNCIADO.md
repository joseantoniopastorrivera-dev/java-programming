# Puntuaciones en fichero binario (UT09)

Guardar y leer datos con tipo (`int`, `long`, `String`) en un fichero binario con `DataOutputStream` y `DataInputStream`.

## Enunciado

1. `TablaPuntuaciones` guarda hasta 10 récords (jugador, puntos y fecha en milisegundos), siempre
   ordenados de mayor a menor. `agregar` devuelve la posición en la que entra o -1 si no entra.
2. `guardar(File f)` escribe primero cuántos récords hay y luego cada uno con `writeUTF`,
   `writeInt` y `writeLong`. `cargar(File f)` los lee en el mismo orden.
3. `PruebaPuntuaciones` guarda la tabla, la carga en otra y comprueba que son iguales. Muestra
   también el tamaño del fichero y explica por qué no se puede abrir con el Bloc de notas.

## Compilar y ejecutar

Desde `ut09-entrada-y-salida-de-datos/`:

```bash
javac puntuaciones_binario/*.java
java puntuaciones_binario.PruebaPuntuaciones
```
