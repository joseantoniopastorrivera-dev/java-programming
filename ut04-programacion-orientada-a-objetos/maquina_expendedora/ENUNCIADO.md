# Máquina expendedora (UT04)

Máquina de refrescos que vende productos y devuelve el cambio con el menor número de monedas.

## Enunciado

1. `Producto`: nombre, precio en céntimos y unidades. `hayStock()` y `retirarUnidad()`.
2. `MaquinaExpendedora` con un array de productos (huecos numerados desde 0) y el saldo introducido:
   - `introducirMoneda(int centimos)` solo acepta monedas de 5, 10, 20, 50, 100 y 200 céntimos.
   - `comprar(int hueco)` devuelve un texto con el resultado: hueco inexistente, agotado, saldo
     insuficiente o producto entregado con el cambio.
   - `cambio(int centimos)` reparte el cambio de las monedas más grandes a las más pequeñas.
   - `cancelar()` devuelve el saldo y lo pone a 0. Lleva la recaudación total.
3. `PruebaMaquinaExpendedora` prueba una compra con cambio, un agotado y una moneda falsa.

## Compilar y ejecutar

Desde `ut04-programacion-orientada-a-objetos/`:

```bash
javac maquina_expendedora/*.java
java maquina_expendedora.PruebaMaquinaExpendedora
```
