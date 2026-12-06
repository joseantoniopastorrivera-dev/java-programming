# Envíos de paquetería (UT05)

Jerarquía de envíos con una clase abstracta, herencia en dos niveles y ordenación por coste.

## Enunciado

1. `Envio` (abstracta) con código, peso y destino:
   - El constructor rechaza pesos fuera de (0, 30] kg y destinos vacíos (`IllegalArgumentException`).
   - El código se genera solo: `ENV-0001`, `ENV-0002`...
   - Métodos abstractos `coste()` y `tipo()`, y un método `final` `etiqueta()` que los usa.
   - Implementa `Comparable<Envio>` para ordenar por coste.
2. `EnvioNormal`: 3 € más 1 € por kilo; los kilos que pasan de 10 cuestan la mitad.
3. `EnvioUrgente` (hereda de `EnvioNormal`): el coste normal por 1,5, y 4 € más si es para el mismo día.
4. `PruebaEnvios` usa un array de `Envio`, suma el total, lo ordena con `Arrays.sort` y prueba las validaciones.

## Compilar y ejecutar

Desde `ut05-programacion-orientada-a-objetos-avanzada/ejerciciospooavanzada/`:

```bash
javac envios/*.java
java envios.PruebaEnvios
```
