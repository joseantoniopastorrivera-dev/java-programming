# Copia de seguridad de una carpeta (UT09, `java.nio.file`)

Copiar una carpeta entera con sus subcarpetas, pero solo los ficheros nuevos o modificados
desde la última copia (copia incremental), como hacen los programas de copias de seguridad.

## Enunciado

1. `CopiaSeguridad.copiar(Path origen, Path destino)`:
   - Recorre el origen con `Files.walk` y recrea en el destino la misma estructura de carpetas
     (`relativize` y `resolve`).
   - Un fichero se copia si no existe en el destino o si su fecha de modificación es más
     reciente. Si no, se salta.
   - Devuelve un `Resumen` con los ficheros copiados, los saltados y los bytes copiados.
   - Lanza `IllegalArgumentException` si el origen no es una carpeta o si el destino está dentro
     del origen (se copiaría a sí mismo sin fin).
2. `PruebaCopia` crea una estructura de prueba en una carpeta temporal, hace una primera copia,
   modifica y añade ficheros, hace la segunda copia y comprueba que solo se copian los cambios.

## Compilar y ejecutar

Desde `ut09-entrada-y-salida-de-datos/`:

```bash
javac copia_seguridad/*.java
java copia_seguridad.PruebaCopia
```
