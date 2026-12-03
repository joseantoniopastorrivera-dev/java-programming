# Almacén con stock (UT06)

Excepción propia no comprobada, `finally` para el registro y `try-with-resources` con un recurso propio.

## Enunciado

1. `StockInsuficienteException` (hereda de `RuntimeException`) con el producto, lo pedido y lo que hay.
2. `Almacen` guarda las unidades de 5 productos en un array y `retirar(int producto, int unidades)`
   lanza `StockInsuficienteException` o `IndexOutOfBoundsException` si el producto no existe.
3. `Registro` implementa `AutoCloseable`: apunta operaciones y, al cerrarse, muestra el resumen.
4. `PruebaAlmacen` procesa un pedido de varias líneas dentro de un `try-with-resources`: si una línea
   falla, se apunta el error y se sigue con la siguiente; el registro se cierra siempre.

## Compilar y ejecutar

Desde `ut06-manejo-de-excepciones/`:

```bash
javac almacen_stock/*.java
java almacen_stock.PruebaAlmacen
```
