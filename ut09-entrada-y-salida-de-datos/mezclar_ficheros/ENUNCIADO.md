# Mezclar ficheros ordenados (UT09)

Leer dos ficheros a la vez sin cargarlos enteros en memoria (la idea de la ordenación externa).

## Enunciado

1. Hay dos ficheros de texto con un nombre por línea, cada uno ordenado alfabéticamente.
2. `MezcladorFicheros.mezclar(File a, File b, File salida)` los lee a la vez con dos
   `BufferedReader`, escribe en `salida` todos los nombres en orden sin repetir y devuelve
   cuántos ha escrito. No puede usar listas: solo la línea actual de cada fichero.
3. `comprobarOrden(File f)` devuelve el número de la primera línea fuera de orden o 0 si está bien.
4. `PruebaMezclador` genera dos ficheros, los mezcla y comprueba el resultado.

## Compilar y ejecutar

Desde `ut09-entrada-y-salida-de-datos/`:

```bash
javac mezclar_ficheros/*.java
java mezclar_ficheros.PruebaMezclador
```
