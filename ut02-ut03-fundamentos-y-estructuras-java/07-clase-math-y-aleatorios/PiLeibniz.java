//Autor: JAPR
//Fecha: 15/Dic/2026
//Realiza un programa que aproxime pi con la serie de Leibniz: pi/4 = 1 - 1/3 + 1/5 - 1/7 + ...
//Comprueba con un millón de términos que el error es menor que 0,00001.

//Nombre de la clase
public class PiLeibniz {

    // Método que aproxima pi con n términos
    static double aproximarPi(int n) {
        double suma = 0;
        double signo = 1;
        for (int k = 0; k < n; k++) {
            suma += signo / (2 * k + 1);
            signo = -signo; // Alternamos suma y resta
        }
        return 4 * suma;
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Declaramos variables
        int[] terminos = {10, 1000, 1000000};
        int fallos = 0;

        // Mostramos la aproximación y su error
        System.out.println("---PI CON LEIBNIZ---");
        for (int n : terminos) {
            double r = aproximarPi(n);
            System.out.println(n + " términos -> " + r + " (error " + Math.abs(r - Math.PI) + ")");
        }
        if (Math.abs(aproximarPi(1000000) - Math.PI) > 1e-5) fallos++;

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
