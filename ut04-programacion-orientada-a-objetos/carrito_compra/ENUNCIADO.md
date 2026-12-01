# Carrito de la compra (UT04)

Varias clases que colaboran: un carrito tiene líneas y cada línea tiene un producto. Los importes
se calculan con `BigDecimal`, porque `double` no representa bien los céntimos (0.1 + 0.2 no da 0.3).

## Enunciado

1. `Producto`: código, nombre, precio (`BigDecimal`) y tipo de IVA (enum `Iva`: `GENERAL` 21 %,
   `REDUCIDO` 10 %, `SUPERREDUCIDO` 4 %).
2. `LineaCarrito`: un producto y sus unidades. `subtotal()` sin IVA.
3. `Carrito`:
   - `anadir(producto, unidades)`: si el producto ya está, suma unidades en vez de crear otra línea.
   - `quitar(codigo, unidades)`: si se quedan en 0, borra la línea.
   - `aplicarCupon(String)`: `DAM10` descuenta un 10 % de la base. Solo un cupón por carrito.
   - `base()`, `iva()` (sumando el de cada línea con su tipo), `total()`, todo redondeado a 2
     decimales con `RoundingMode.HALF_UP`.
   - `ticket()`: texto con las líneas, el desglose y el total.
4. `PruebaCarrito` comprueba los importes con céntimos exactos y muestra que con `double` saldría mal.

## Compilar y ejecutar

Desde `ut04-programacion-orientada-a-objetos/`:

```bash
javac carrito_compra/*.java
java carrito_compra.PruebaCarrito
```
