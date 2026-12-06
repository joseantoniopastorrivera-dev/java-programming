# Parking (UT04)

Parking con un número fijo de plazas que cobra por minutos al salir.

## Enunciado

1. `Plaza` con su número, la matrícula del coche aparcado (o ninguna) y el minuto de entrada:
   - `ocupar(matricula, minuto)` y `liberar(minutoSalida)`, que devuelve los minutos que estuvo ocupada.
2. `Parking` con un array de plazas creado en el constructor (`IllegalArgumentException` si no hay plazas):
   - `entrar(matricula, minuto)` aparca en la primera plaza libre y devuelve su número; devuelve -1
     si está lleno, si la matrícula está vacía o si ese coche ya está dentro.
   - `salir(matricula, minuto)` libera la plaza y cobra 0,05 € por minuto, con un tope de 20 €;
     devuelve -1 si el coche no estaba y lanza `IllegalArgumentException` si el minuto de salida es
     anterior al de entrada.
   - `plazasLibres()`, la caja acumulada y un `toString()` con una línea por plaza.
3. `PruebaParking` llena el parking, saca coches, comprueba el cobro y el tope.

## Compilar y ejecutar

Desde `ut04-programacion-orientada-a-objetos/`:

```bash
javac parking/*.java
java parking.PruebaParking
```
