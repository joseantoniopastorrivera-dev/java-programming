//Autor: JAPR
//Fecha: 29/Nov/2026
//Pruebas de la lógica PruebaConversor.java (sin ventanas)

package conversor_temperatura;

public class PruebaConversor {
    private static int fallos = 0;

    // Compara con un margen: dos double casi nunca son exactamente iguales
    private static void comprobar(String caso, double obtenido, double esperado) {
        boolean ok = Math.abs(obtenido - esperado) < 0.001;
        if (!ok) {
            fallos++;
        }
        System.out.printf("%-28s %10.3f  %s%n", caso, obtenido, ok ? "OK" : "FALLO (esperado " + esperado + ")");
    }

    public static void main(String[] args) {
        comprobar("100 °C a °F", Conversor.convertir(100, Escala.CELSIUS, Escala.FAHRENHEIT), 212);
        comprobar("32 °F a °C", Conversor.convertir(32, Escala.FAHRENHEIT, Escala.CELSIUS), 0);
        comprobar("0 K a °C", Conversor.convertir(0, Escala.KELVIN, Escala.CELSIUS), -273.15);
        comprobar("-40 °F a °C (se cruzan)", Conversor.convertir(-40, Escala.FAHRENHEIT, Escala.CELSIUS), -40);
        comprobar("98,6 °F a K", Conversor.convertir(98.6, Escala.FAHRENHEIT, Escala.KELVIN), 310.15);
        comprobar("25 °C a °C", Conversor.convertir(25, Escala.CELSIUS, Escala.CELSIUS), 25);

        // Ida y vuelta: convertir y deshacer debe dar el valor de partida
        for (Escala a : Escala.values()) {
            for (Escala b : Escala.values()) {
                double ida = Conversor.convertir(300, a, b);
                comprobar("300 " + a.getSimbolo() + " ida y vuelta por " + b.getSimbolo(),
                        Conversor.convertir(ida, b, a), 300);
            }
        }

        try {
            Conversor.convertir(-10, Escala.KELVIN, Escala.CELSIUS);
            fallos++;
            System.out.println("FALLO: -10 K debería dar error");
        } catch (IllegalArgumentException e) {
            System.out.println("-10 K rechazado: " + e.getMessage());
        }

        System.out.println("Texto del combo: " + Escala.FAHRENHEIT);
        System.out.println(fallos == 0 ? "Todas las pruebas OK" : fallos + " pruebas fallidas");
    }
}
