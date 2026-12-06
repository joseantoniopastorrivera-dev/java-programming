# Reserva de butacas (UT06)

Sala de cine que reserva butacas y avisa con excepciones cuando no puede.

## Enunciado

1. `ButacaOcupadaException`: excepción comprobada (hereda de `Exception`) con la fila y el asiento.
2. `SalaCine` con una matriz `boolean` de butacas (filas y asientos se cuentan desde 0):
   - El constructor rechaza salas sin filas o sin asientos (`IllegalArgumentException`).
   - `reservar(fila, asiento)` lanza `ButacaOcupadaException` si ya está reservada e
     `IndexOutOfBoundsException` si la butaca no existe.
   - `reservarGrupo(fila, desde, n)` reserva `n` butacas seguidas o ninguna: primero las comprueba
     todas y solo después las marca.
   - `cancelar(fila, asiento)` devuelve si estaba reservada, `libres()` cuenta las libres y
     `toString()` dibuja la sala con `O` y `X`.
3. `PruebaReservas` comprueba que un grupo fallido no deja reservas a medias.

## Compilar y ejecutar

Desde `ut06-manejo-de-excepciones/`:

```bash
javac reserva_butacas/*.java
java reserva_butacas.PruebaReservas
```
