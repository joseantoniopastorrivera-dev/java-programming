# Tarjeta de transporte (UT04)

Tarjeta con saldo que paga viajes, con tarifa joven y transbordo gratis.

## Enunciado

1. `TarjetaTransporte` con número, tipo (joven o no), saldo y viajes hechos:
   - El número se asigna solo, con un contador `static` compartido por todas las tarjetas.
   - `recargar(importe)` suma saldo (`IllegalArgumentException` si el importe no es positivo).
   - `validar(minuto)` cobra 1,50 € (0,75 € con tarifa joven) y devuelve lo cobrado. Si han pasado
     menos de 60 minutos desde el último pago, el viaje es gratis. Sin saldo suficiente devuelve -1
     y no cobra.
   - `toString()` muestra número, saldo y viajes.
2. `PruebaTarjeta` comprueba recargas, tarifas, transbordos, falta de saldo y numeración.

## Compilar y ejecutar

Desde `ut04-programacion-orientada-a-objetos/`:

```bash
javac tarjeta_transporte/*.java
java tarjeta_transporte.PruebaTarjeta
```
