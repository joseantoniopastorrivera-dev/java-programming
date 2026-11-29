# Informe de ventas con streams (UT07, introducción a la API Stream)

Los mismos recorridos de colecciones que en el resto de la unidad, hechos con la API
`Stream` de Java 8 (`filter`, `map`, `collect`…). Cada método se escribe **dos veces**, con
bucles y con streams, para comparar las dos formas.

## Enunciado

1. `Venta`: producto, categoría, unidades, precio unitario y mes (1-12). `importe()` = unidades × precio.
2. `InformeVentas`, sobre una `List<Venta>`:
   - `totalBucle()` / `totalStream()`: importe total.
   - `categoriasBucle()` / `categoriasStream()`: categorías distintas en orden alfabético.
   - `importePorCategoria()`: un `Map<String, Double>` con `Collectors.groupingBy`.
   - `topProductos(int n)`: los `n` productos con más importe acumulado.
   - `mejorMes()`: el mes con más ventas (devuelve un `Optional<Integer>`, vacío si no hay ventas).
3. `PruebaInformeVentas` comprueba que las dos versiones dan lo mismo y muestra el informe.

## Compilar y ejecutar

Desde `ut07-colecciones-y-estructuras-de-datos/`:

```bash
javac informe_ventas_streams/*.java
java informe_ventas_streams.PruebaInformeVentas
```
