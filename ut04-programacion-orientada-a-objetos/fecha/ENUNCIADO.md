# Fecha (UT04)

Fecha del calendario que se valida sola y sabe avanzar día a día.

## Enunciado

1. `Fecha` inmutable con día, mes y año (de 1900 a 2100):
   - El constructor lanza `IllegalArgumentException` si la fecha no existe (30 de febrero,
     29 de febrero de un año no bisiesto, mes 13…).
   - Métodos estáticos `esBisiesto(int anio)` y `diasDelMes(int mes, int anio)`.
   - `siguiente()` devuelve una fecha nueva con el día siguiente (cambia de mes y de año).
   - `diaDelAnio()` (1 de enero = 1), `compareTo(Fecha otra)` y `diasHasta(Fecha otra)`.
   - `toString()` en formato `dd/mm/aaaa`.
2. `PruebaFecha` comprueba bisiestos, fechas imposibles y cambios de año, y compara los
   resultados con `java.time.LocalDate`.

## Compilar y ejecutar

Desde `ut04-programacion-orientada-a-objetos/`:

```bash
javac fecha/*.java
java fecha.PruebaFecha
```
