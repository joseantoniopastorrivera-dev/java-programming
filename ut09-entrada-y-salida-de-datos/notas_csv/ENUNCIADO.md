# Notas desde CSV (UT09)

Leer un CSV, calcular resultados y escribir un informe en otro fichero.

## Enunciado

1. El CSV tiene la cabecera `alumno;examen1;examen2;practicas` y una línea por alumno. Las notas
   usan coma decimal y puede haber líneas mal escritas.
2. `InformeNotas`:
   - `leer(Path csv)` devuelve la lista de alumnos (`nombre` y nota final = 35 % de cada examen
     + 30 % de prácticas) y apunta en una lista de errores las líneas que no se pueden leer.
   - `escribir(Path salida)` crea un informe ordenado por nota con `PrintWriter` y la media de la clase.
3. `PruebaInforme` trabaja con ficheros temporales.

## Compilar y ejecutar

Desde `ut09-entrada-y-salida-de-datos/`:

```bash
javac notas_csv/*.java
java notas_csv.PruebaInforme
```
