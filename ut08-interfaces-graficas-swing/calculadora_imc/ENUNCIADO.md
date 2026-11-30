# Calculadora de IMC (UT08, Swing con sliders y colores)

Tercera ventana Swing: dos `JSlider` (peso y altura) que recalculan el índice de masa corporal
en cuanto se mueven, con un `ChangeListener` en vez de un botón.

## Enunciado

1. `Imc` (lógica, sin Swing):
   - `calcular(double kg, double cm)`: peso / altura² (altura en metros). Valores fuera de un
     rango razonable (20-300 kg, 100-250 cm): `IllegalArgumentException`.
   - `clasificar(double imc)` devuelve un `enum Categoria` (`BAJO_PESO`, `NORMAL`, `SOBREPESO`,
     `OBESIDAD`) según los cortes habituales de 18,5, 25 y 30.
   - Es un ejercicio de programación, no una herramienta médica, y la ventana lo indica.
2. `VentanaImc`: dos sliders con marcas, dos etiquetas con su valor y una etiqueta grande con el
   IMC y la categoría, pintada de un color distinto según la categoría.
3. `PruebaImc` comprueba la lógica. `MainImc` abre la ventana.

## Compilar y ejecutar

Desde `ut08-interfaces-graficas-swing/`:

```bash
javac calculadora_imc/*.java
java calculadora_imc.PruebaImc
java calculadora_imc.MainImc
```
