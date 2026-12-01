//Autor: JAPR
//Fecha: 29/Nov/2026
//Clase PruebaConversor.java
//Prueba la lógica del conversor sin ventanas: conversiones conocidas, ida y vuelta y el cero absoluto.

//Carpeta a la que pertenece
package conversor_temperatura;

//Nombre de la clase
public class PruebaConversor {

    // Contador de pruebas fallidas
    private static int fallos = 0;

    // Método que compara con un margen, porque dos double casi nunca son exactamente iguales
    private static void comprobar(String caso, double obtenido, double esperado) {
        boolean ok = Math.abs(obtenido - esperado) < 0.001;
        if (!ok) {
            fallos++;
        }
        System.out.printf("%-28s %10.3f  %s%n", caso, obtenido, ok ? "OK" : "FALLO (esperado " + esperado + ")");
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Probamos conversiones conocidas
        comprobar("100 °C a °F", Conversor.convertir(100, Escala.CELSIUS, Escala.FAHRENHEIT), 212);
        comprobar("32 °F a °C", Conversor.convertir(32, Escala.FAHRENHEIT, Escala.CELSIUS), 0);
        comprobar("0 K a °C", Conversor.convertir(0, Escala.KELVIN, Escala.CELSIUS), -273.15);
        comprobar("-40 °F a °C (se cruzan)", Conversor.convertir(-40, Escala.FAHRENHEIT, Escala.CELSIUS), -40);
        comprobar("98,6 °F a K", Conversor.convertir(98.6, Escala.FAHRENHEIT, Escala.KELVIN), 310.15);
        comprobar("25 °C a °C", Conversor.convertir(25, Escala.CELSIUS, Escala.CELSIUS), 25);

        // Ida y vuelta: convertir y deshacer tiene que dar el valor de partida
        for (Escala a : Escala.values()) {
            for (Escala b : Escala.values()) {
                double ida = Conversor.convertir(300, a, b);
                comprobar("300 " + a.getSimbolo() + " ida y vuelta por " + b.getSimbolo(),
                        Conversor.convertir(ida, b, a), 300);
            }
        }

        // Probamos una temperatura por debajo del cero absoluto
        try {
            Conversor.convertir(-10, Escala.KELVIN, Escala.CELSIUS);
            fallos++;
            System.out.println("FALLO: -10 K debería dar error");
        } catch (IllegalArgumentException e) {
            System.out.println("-10 K rechazado: " + e.getMessage());
        }

        // Veredicto final
        System.out.println("Texto del combo: " + Escala.FAHRENHEIT);
        System.out.println(fallos == 0 ? "Todas las pruebas OK" : fallos + " pruebas fallidas");
    }
}
