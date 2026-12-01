# Cronómetro (UT08, `javax.swing.Timer`)

Una ventana que se actualiza sola cada pocos milisegundos. Para eso se usa `javax.swing.Timer`, que
lanza sus eventos en el hilo de Swing: nunca hay que usar `Thread.sleep` dentro de la ventana,
porque la congelaría.

## Enunciado

1. `Cronometro` (lógica, sin Swing): `iniciar`, `pausar`, `reiniciar` y `vuelta` (guarda el tiempo
   parcial). El tiempo se mide con un reloj que se le pasa al constructor (`LongSupplier`), así las
   pruebas pueden usar un reloj falso y no tienen que esperar de verdad.
   - `formatear(long ms)` da `mm:ss.cc` (minutos, segundos y centésimas).
2. `VentanaCronometro`: etiqueta grande con el tiempo, botones Iniciar/Pausar, Vuelta y Reiniciar,
   y una `JList` con las vueltas. Un `Timer` de 30 ms refresca la etiqueta. Los botones se
   activan y desactivan según el estado.
3. `PruebaCronometro` prueba la lógica con un reloj falso. `MainCronometro` abre la ventana.

## Compilar y ejecutar

Desde `ut08-interfaces-graficas-swing/`:

```bash
javac cronometro/*.java
java cronometro.PruebaCronometro
java cronometro.MainCronometro
```
