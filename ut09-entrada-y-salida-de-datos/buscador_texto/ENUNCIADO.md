# Buscador de texto en ficheros (UT09, un `grep` sencillo)

Buscar una palabra en todos los ficheros `.txt` de una carpeta y sus subcarpetas, y mostrar en qué
fichero, línea y columna aparece, como hace el comando `grep` o la búsqueda del IDE.

## Enunciado

1. `Coincidencia`: ruta del fichero, número de línea, columna y el texto de la línea.
2. `BuscadorTexto`:
   - `buscar(Path carpeta, String texto, boolean ignorarMayusculas)`: recorre con `Files.walk` los
     ficheros terminados en `.txt` y devuelve todas las coincidencias, varias por línea si las hay.
   - Los ficheros que no se pueden leer como UTF-8 se saltan y se cuentan, sin parar la búsqueda.
   - `resumenPorFichero(List<Coincidencia>)`: cuántas hay en cada fichero (`TreeMap`).
3. `PruebaBuscador` crea unos ficheros de apuntes en una carpeta temporal, incluido uno que no es
   UTF-8 y otro que no es `.txt`, y prueba la búsqueda con y sin distinguir mayúsculas.

## Compilar y ejecutar

Desde `ut09-entrada-y-salida-de-datos/`:

```bash
javac buscador_texto/*.java
java buscador_texto.PruebaBuscador
```
