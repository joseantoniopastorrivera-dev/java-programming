//Autor: JAPR
//Fecha: 15/Dic/2026
//Realiza un programa que calcule el coseno con la serie de Taylor: 1 - x^2/2! + x^4/4! - ...
//y compruebe con 20 términos que coincide con Math.cos.

//Nombre de la clase
public class CosenoTaylor {

    // Método que aproxima el coseno
    static double coseno(double x) {
        double suma = 0;
        double termino = 1; // El primer término es 1
        for (int k = 1; k <= 20; k++) {
            suma += termino;
            termino *= -x * x / ((2 * k - 1) * (2 * k)); // Cada término sale del anterior
        }
        return suma;
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Declaramos los casos de prueba
        double[] casos = {0, Math.PI / 3, Math.PI, 2.5, -1};
        int fallos = 0;

        // Recorremos los casos y comparamos con Math.cos
        System.out.println("---COSENO CON TAYLOR---");
        for (double x : casos) {
            double r = coseno(x);
            System.out.println("cos(" + x + ") -> " + r + " / Math.cos " + Math.cos(x));
            if (Math.abs(r - Math.cos(x)) > 1e-10) fallos++;
        }

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
