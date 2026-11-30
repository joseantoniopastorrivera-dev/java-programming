# Cajero automático (UT06)

Un cajero con PIN y límites, donde cada fallo tiene su propia excepción dentro de una jerarquía.
Practica capturar por la clase madre o por las hijas, según lo que haga falta.

## Enunciado

1. Jerarquía de excepciones comprobadas:
   - `CajeroException` (madre).
   - `PinIncorrectoException`: guarda los intentos que quedan.
   - `TarjetaBloqueadaException`: tras 3 PIN incorrectos.
   - `OperacionNoValidaException`: cantidad no múltiplo de 10, por encima del límite diario
     (600 €), sin saldo o sin billetes en el cajero.
2. `Cajero`:
   - `introducirPin(String)`: bloquea la tarjeta al tercer fallo. Un PIN correcto reinicia los
     intentos. Hasta validar el PIN no se puede operar (`IllegalStateException`).
   - `retirar(int cantidad)`: entrega billetes de 50, 20 y 10, empezando por los más grandes y
     según los que queden en el cajero. Devuelve el desglose.
   - `consultarSaldo()` y `retirarTarjeta()` (cierra la sesión).
3. `PruebaCajero` simula una sesión con fallos de PIN, retiradas válidas y no válidas y el bloqueo.

## Compilar y ejecutar

Desde `ut06-manejo-de-excepciones/`:

```bash
javac cajero_automatico/*.java
java cajero_automatico.PruebaCajero
```
