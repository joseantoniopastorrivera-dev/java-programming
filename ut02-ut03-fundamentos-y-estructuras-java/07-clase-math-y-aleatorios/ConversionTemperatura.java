//Autor: JAPR
//Fecha: 15/Dic/2026
//Realiza un programa que pase grados Celsius a Fahrenheit (F = C * 9 / 5 + 32) y al revés,
//y compruebe que ir y volver deja la temperatura como estaba.

//Nombre de la clase
public class ConversionTemperatura {

    // Método que pasa de Celsius a Fahrenheit
    static double aFahrenheit(double c) {
        return c * 9 / 5 + 32;
    }

    // Método que pasa de Fahrenheit a Celsius
    static double aCelsius(double f) {
        return (f - 32) * 5 / 9;
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Declaramos los casos de prueba y lo que esperamos
        double[] celsius = {0, 100, -40, 37};
        double[] esperado = {32, 212, -40, 98.6};
        int fallos = 0;

        // Recorremos los casos y comparamos
        System.out.println("---CONVERSIÓN DE TEMPERATURA---");
        for (int i = 0; i < celsius.length; i++) {
            double f = aFahrenheit(celsius[i]);
            System.out.println(celsius[i] + " ºC -> " + f + " ºF");
            if (Math.abs(f - esperado[i]) > 1e-9) fallos++;
            if (Math.abs(aCelsius(f) - celsius[i]) > 1e-9) fallos++; // Ida y vuelta
        }

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
