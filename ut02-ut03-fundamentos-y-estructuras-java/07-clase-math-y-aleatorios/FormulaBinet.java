//Autor: JAPR
//Fecha: 15/Dic/2026
//Realiza un programa que calcule los términos de Fibonacci con la fórmula de Binet,
//F(n) = (phi^n - psi^n) / raíz de 5, y compruebe que coinciden con los del bucle hasta n = 40.

//Nombre de la clase
public class FormulaBinet {

    // Método que calcula Fibonacci con la fórmula de Binet
    static long binet(int n) {
        double phi = (1 + Math.sqrt(5)) / 2; // El número áureo
        double psi = (1 - Math.sqrt(5)) / 2;
        return Math.round((Math.pow(phi, n) - Math.pow(psi, n)) / Math.sqrt(5)); // Redondeamos para quitar el error de los decimales
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Declaramos variables
        long a = 0;
        long b = 1;
        int fallos = 0;

        // Comparamos la fórmula con el bucle término a término
        System.out.println("---FÓRMULA DE BINET---");
        for (int n = 0; n <= 40; n++) {
            long r = binet(n);
            if (n % 10 == 0) System.out.println("F(" + n + ") = " + r); // Mostramos solo algunos
            if (r != a) fallos++;
            long siguiente = a + b;
            a = b;
            b = siguiente;
        }

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
