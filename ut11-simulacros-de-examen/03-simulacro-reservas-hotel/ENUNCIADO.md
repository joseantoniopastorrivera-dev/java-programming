# Simulacro 3: reservas de hotel (UT11)

Tercer simulacro integral, en la línea de los de alquiler de vehículos y gestión de pedidos:
junta enumerados, herencia de excepciones, colecciones, fechas y lógica de negocio.

## Enunciado

1. `TipoHabitacion` (enum): `INDIVIDUAL` (1 persona, 60 €/noche), `DOBLE` (2, 90 €) y
   `SUITE` (4, 180 €).
2. `Habitacion`: número y tipo.
3. `Reserva`: código autogenerado (`R0001`, `R0002`…), habitación, cliente, fecha de entrada
   y de salida (`LocalDate`) y número de personas.
   - `noches()` con `ChronoUnit.DAYS.between`.
   - `seSolapa(LocalDate entrada, LocalDate salida)`: el día de salida queda libre para otra entrada.
   - `importe()`: precio × noches, con un 15 % de descuento a partir de 7 noches.
4. `ReservaException` (comprobada) para cualquier reserva imposible.
5. `Hotel`:
   - `TreeMap<Integer, Habitacion>` de habitaciones y `List<Reserva>` de reservas.
   - `reservar(numero, cliente, entrada, salida, personas)`: comprueba que la habitación
     existe, que las fechas tienen sentido (salida después de entrada), que caben las personas
     y que no se solapa con otra reserva.
   - `cancelar(codigo)`.
   - `disponibles(entrada, salida, personas)`: habitaciones libres que tienen sitio.
   - `ocupacion(LocalDate dia)`: porcentaje de habitaciones ocupadas esa noche.
   - `facturacionPorTipo()`: un `EnumMap<TipoHabitacion, Double>`.
6. `PruebaHotel` prueba todos los casos.

## Compilar y ejecutar

Desde esta carpeta (`03-simulacro-reservas-hotel/`):

```bash
javac reservas_hotel/*.java
java reservas_hotel.PruebaHotel
```
