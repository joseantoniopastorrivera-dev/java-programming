# Formas de pago (UT05)

Interfaz con constante y método estático, clases que la implementan con reglas distintas y una tienda que cobra sin saber cómo se paga.

## Enunciado

1. Interfaz `FormaPago` con `boolean pagar(double importe)`, `double comision(double importe)`
   y un método estático `redondear(double)` a dos decimales.
2. `Tarjeta` (límite de crédito, comisión del 1 %), `Bizum` (máximo 500 € por pago, sin comisión)
   y `Efectivo` (lo que haya en la cartera; calcula la vuelta).
3. `Tienda` cobra un carrito probando las formas de pago en orden hasta que una acepta y guarda
   el total cobrado y las comisiones.

## Compilar y ejecutar

Desde `ut05-programacion-orientada-a-objetos-avanzada/ejerciciospooavanzada/`:

```bash
javac formas_pago/*.java
java formas_pago.PruebaFormasPago
```
