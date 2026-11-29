# Flota de vehículos ampliada (UT05, ampliación de `vehiculo`)

Ampliación de [`vehiculo`](../vehiculo/) (febrero de 2026), donde `Vehiculo` era una clase
normal con marca, modelo y matrícula, y `Coche`, `Moto` y `Camion` heredaban de ella. Aquí
`Vehiculo` pasa a ser abstracta, se añade una interfaz para los eléctricos y una flota que
calcula el coste de los alquileres.

## Enunciado

1. `Vehiculo` abstracta: matrícula (formato `1234ABC`, validado con una expresión regular),
   marca, modelo y kilómetros. `recorrer(double km)` suma kilómetros.
   - `abstract double precioDia()`.
   - `costeAlquiler(int dias)`: precio por día × días, con un 10 % de descuento a partir de 7 días.
2. Interfaz `Electrico`: `int autonomiaKm()`, `void cargar()` y la constante `PRECIO_KWH`.
3. Hijas:
   - `Coche`: plazas. 40 €/día y 5 € más por cada plaza por encima de 5.
   - `Moto`: cilindrada. 25 €/día, o 35 € si pasa de 500 cc.
   - `Furgoneta`: carga en kg. 60 €/día y 10 € más por cada 500 kg empezados.
   - `CocheElectrico` extiende `Coche` e implementa `Electrico`: un 20 % más barato y con
     batería. `recorrer` gasta batería y lanza `IllegalStateException` si no llega.
4. `Flota`: alta sin matrículas repetidas, búsqueda por matrícula, `electricos()` (usa
   `instanceof` con la interfaz), los más usados por kilómetros y el coste de un alquiler
   de varios vehículos.
5. `PruebaFlota` lo prueba todo.

## Compilar y ejecutar

Desde `ut05-programacion-orientada-a-objetos-avanzada/ejerciciospooavanzada/`:

```bash
javac flota_ampliada/*.java
java flota_ampliada.PruebaFlota
```
