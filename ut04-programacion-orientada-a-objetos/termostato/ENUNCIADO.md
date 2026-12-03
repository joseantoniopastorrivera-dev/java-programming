# Termostato (UT04)

Clase que decide qué hacer (calentar, enfriar o nada) según la temperatura y un margen.

## Enunciado

1. `Termostato` con temperatura objetivo, margen (por defecto 0,5 °C) y temperatura actual:
   - El objetivo solo admite valores entre 10 y 30 °C (`IllegalArgumentException` si no).
   - `subir()` y `bajar()` cambian el objetivo de 0,5 en 0,5 sin salirse de los límites.
   - `leerTemperatura(double t)` guarda la lectura del sensor.
   - `accion()` devuelve `"CALENTAR"` si la actual está por debajo de objetivo − margen,
     `"ENFRIAR"` si está por encima de objetivo + margen y `"ESPERAR"` en otro caso.
   - Lleva la cuenta de cuántas veces ha pedido calentar o enfriar.
2. `PruebaTermostato` simula un día con una lista de lecturas.

## Compilar y ejecutar

Desde `ut04-programacion-orientada-a-objetos/`:

```bash
javac termostato/*.java
java termostato.PruebaTermostato
```
