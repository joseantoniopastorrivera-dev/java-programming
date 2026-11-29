# Conversor de temperatura (UT08, ampliación de los ejercicios Swing)

Ampliación de [`Calculadora.java`](../Calculadora.java) y de los ejercicios 1 y 2 de Swing.
Se separa la lógica (una clase sin Swing que se puede probar sola) de la ventana.

## Enunciado

1. Enumerado `Escala` con `CELSIUS`, `FAHRENHEIT` y `KELVIN`, cada uno con su símbolo.
2. `Conversor`, sin nada de Swing:
   - `aCelsius(double valor, Escala desde)` y `desdeCelsius(double c, Escala hacia)`.
   - `convertir(double valor, Escala desde, Escala hacia)` pasa siempre por Celsius.
   - Lanza `IllegalArgumentException` si el resultado queda por debajo del cero absoluto
     (-273,15 °C).
3. `VentanaConversor` (`JFrame`), con un `GridLayout`:
   - Un `JTextField` para el valor, dos `JComboBox<Escala>`, un botón «Convertir» y una
     etiqueta con el resultado.
   - Si el texto no es un número o la temperatura es imposible, el error sale en un
     `JOptionPane` y no se cierra el programa.
   - Pulsar Intro en el campo de texto también convierte.
4. `PruebaConversor` comprueba la lógica sin abrir ventanas. `MainConversor` abre la ventana
   en el hilo de eventos de Swing (`SwingUtilities.invokeLater`).

## Compilar y ejecutar

Desde `ut08-interfaces-graficas-swing/`:

```bash
javac conversor_temperatura/*.java
java conversor_temperatura.PruebaConversor
java conversor_temperatura.MainConversor
```
