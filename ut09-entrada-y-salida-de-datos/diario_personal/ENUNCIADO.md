# Diario con fechas (UT09, ficheros y `java.time`)

Un diario que guarda entradas con fecha en un fichero de texto y permite buscarlas. Practica
`LocalDate` (Java 8), el formato de fechas y la escritura añadiendo al final del fichero.

## Enunciado

1. `EntradaDiario`: fecha (`LocalDate`) y texto. Se guarda en una línea con el formato
   `2026-11-29|texto`. El texto no puede contener `|` ni saltos de línea.
2. `Diario`, asociado a un fichero:
   - `escribir(EntradaDiario)` añade la línea al final (`StandardOpenOption.APPEND` y `CREATE`).
   - `leerTodas()` devuelve las entradas ordenadas por fecha. Las líneas mal formadas se
     saltan y se cuentan.
   - `buscar(String palabra)` sin distinguir mayúsculas.
   - `entre(LocalDate desde, LocalDate hasta)`, con las dos fechas incluidas.
   - `rachaMasLarga()`: el mayor número de días seguidos con alguna entrada.
3. `PruebaDiario` usa un fichero temporal, escribe entradas desordenadas y prueba las búsquedas.

## Compilar y ejecutar

Desde `ut09-entrada-y-salida-de-datos/`:

```bash
javac diario_personal/*.java
java diario_personal.PruebaDiario
```
