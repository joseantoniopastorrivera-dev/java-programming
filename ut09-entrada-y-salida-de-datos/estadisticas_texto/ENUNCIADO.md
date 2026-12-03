# Estadísticas de un texto (UT09)

Leer un fichero de texto línea a línea con `BufferedReader` y contar como el comando `wc`.

## Enunciado

1. `EstadisticasTexto` con un método `analizar(File f)` que lee el fichero en UTF-8 con
   `BufferedReader` dentro de un `try-with-resources` y cuenta líneas, palabras, caracteres,
   líneas vacías y la línea más larga (su número y su longitud).
2. Si el fichero no existe, `analizar` lanza `FileNotFoundException` y quien llama decide qué hacer.
3. `PruebaEstadisticas` crea un fichero temporal con un texto conocido, lo analiza y lo borra.

## Compilar y ejecutar

Desde `ut09-entrada-y-salida-de-datos/`:

```bash
javac estadisticas_texto/*.java
java estadisticas_texto.PruebaEstadisticas
```
