//Autor: JAPR
//Fecha: 15/Dic/2026
//Realiza un programa que sume todos los divisores de un número, incluido él mismo.
//Por ejemplo, los divisores de 6 son 1, 2, 3 y 6, que suman 12.

//Nombre de la clase
public class SumaDivisores {

    // Método que suma los divisores
    static int sumaDivisores(int n) {
        int suma = 0;
        for (int i = 1; i <= n; i++) {
            if (n % i == 0) suma += i; // Si el resto es 0, i divide a n
        }
        return suma;
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Declaramos los casos de prueba y lo que esperamos
        int[] casos = {1, 6, 12, 7, 28};
        int[] esperado = {1, 12, 28, 8, 56};
        int fallos = 0;

        // Recorremos los casos y comparamos
        System.out.println("---SUMA DE DIVISORES---");
        for (int i = 0; i < casos.length; i++) {
            int r = sumaDivisores(casos[i]);
            System.out.println(casos[i] + " -> " + r);
            if (r != esperado[i]) fallos++;
        }

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
