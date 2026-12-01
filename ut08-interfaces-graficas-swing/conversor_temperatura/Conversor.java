//Autor: JAPR
//Fecha: 29/Nov/2026
//Clase Conversor.java
//Lógica del conversor (sin Swing): pasa temperaturas entre Celsius, Fahrenheit y Kelvin.

//Carpeta a la que pertenece
package conversor_temperatura;

//Nombre de la clase
public final class Conversor {

    // 1.Constantes
    public static final double CERO_ABSOLUTO_C = -273.15;

    // 2.Constructor
    private Conversor() { } // Lo hacemos privado porque solo tiene métodos static

    // 3.Métodos
    // De cualquier escala a Celsius. En un switch sobre un enum escribimos la constante sin "Escala."
    public static double aCelsius(double valor, Escala desde) {
        switch (desde) {
            case CELSIUS:    return valor;
            case FAHRENHEIT: return (valor - 32) * 5 / 9;
            case KELVIN:     return valor + CERO_ABSOLUTO_C;
            default:         throw new IllegalArgumentException("Escala desconocida"); // El compilador exige un return
        }
    }

    // De Celsius a cualquier escala
    public static double desdeCelsius(double c, Escala hacia) {
        switch (hacia) {
            case CELSIUS:    return c;
            case FAHRENHEIT: return c * 9 / 5 + 32;
            case KELVIN:     return c - CERO_ABSOLUTO_C;
            default:         throw new IllegalArgumentException("Escala desconocida");
        }
    }

    // MÉTODO PARA CONVERTIR
    // Pasamos siempre por Celsius: así no hay que escribir las 6 fórmulas cruzadas
    public static double convertir(double valor, Escala desde, Escala hacia) {
        double c = aCelsius(valor, desde);
        if (c < CERO_ABSOLUTO_C - 1e-9) { // 1e-9: margen por el redondeo de los double
            throw new IllegalArgumentException("Esa temperatura está por debajo del cero absoluto");
        }
        return desdeCelsius(c, hacia);
    }
}
