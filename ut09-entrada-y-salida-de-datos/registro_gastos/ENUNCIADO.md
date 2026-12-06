# Registro de gastos (UT09)

Libro de gastos que se guarda en un fichero CSV y se vuelve a leer sin pararse en las líneas erróneas.

## Enunciado

1. `Categoria`: enum con `COMIDA`, `TRANSPORTE`, `OCIO` y `FACTURAS`, cada una con su nombre para mostrar.
2. `Gasto` con fecha (`LocalDate`), categoría, importe y concepto:
   - Redondea el importe a céntimos y rechaza importes menores de 0,01 y conceptos con `;` o saltos de
     línea (`IllegalArgumentException`).
   - `aCsv()` lo convierte en `2026-12-06;COMIDA;12.50;Menú del día`, siempre con punto decimal.
   - `desdeCsv(linea)` hace lo contrario y lanza `IllegalArgumentException` si algún campo está mal.
3. `LibroGastos`:
   - `guardar(Path)` escribe la cabecera y los gastos en UTF-8 con `try-with-resources`.
   - `cargar(Path)` lee el fichero, salta la cabecera y las líneas en blanco, y apunta las líneas
     erróneas en una lista de errores sin dejar de leer.
   - `totalesPorCategoria()` devuelve un `EnumMap` con la suma de cada categoría y `total()` la suma de todo.
4. `PruebaGastos` trabaja con un fichero temporal que borra al terminar.

## Compilar y ejecutar

Desde `ut09-entrada-y-salida-de-datos/`:

```bash
javac registro_gastos/*.java
java registro_gastos.PruebaGastos
```
