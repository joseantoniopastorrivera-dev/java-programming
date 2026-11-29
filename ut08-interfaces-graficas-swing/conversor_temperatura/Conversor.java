//Autor: JAPR
//Fecha: 29/Nov/2026
//Lógica Conversor.java (sin Swing)

package conversor_temperatura;

public final class Conversor {
    public static final double CERO_ABSOLUTO_C = -273.15;

    private Conversor() { } // Solo métodos static

    // Cualquier escala → Celsius. switch sobre un enum: se escribe la constante sin "Escala."
    public static double aCelsius(double valor, Escala desde) {
        switch (desde) {
            case CELSIUS:    return valor;
            case FAHRENHEIT: return (valor - 32) * 5 / 9;
            case KELVIN:     return valor + CERO_ABSOLUTO_C;
            default:         throw new IllegalArgumentException("Escala desconocida"); // El compilador exige un return
        }
    }

    // Celsius → cualquier escala
    public static double desdeCelsius(double c, Escala hacia) {
        switch (hacia) {
            case CELSIUS:    return c;
            case FAHRENHEIT: return c * 9 / 5 + 32;
            case KELVIN:     return c - CERO_ABSOLUTO_C;
            default:         throw new IllegalArgumentException("Escala desconocida");
        }
    }

    // Pasar siempre por Celsius evita escribir las 6 fórmulas cruzadas
    public static double convertir(double valor, Escala desde, Escala hacia) {
        double c = aCelsius(valor, desde);
        if (c < CERO_ABSOLUTO_C - 1e-9) { // 1e-9: margen por el redondeo de los double
            throw new IllegalArgumentException("Esa temperatura está por debajo del cero absoluto");
        }
        return desdeCelsius(c, hacia);
    }
}
