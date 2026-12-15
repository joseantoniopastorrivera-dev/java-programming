//Autor: JAPR
//Fecha: 15/Dic/2026
//Realiza un programa que diga si un número es abundante, es decir, si la suma de sus divisores propios
//es mayor que él. Por ejemplo, 12 es abundante porque 1 + 2 + 3 + 4 + 6 = 16.

//Nombre de la clase
public class NumeroAbundante {

    // Método que comprueba si un número es abundante
    static boolean esAbundante(int n) {
        int suma = 0;
        for (int i = 1; i <= n / 2; i++) { // Ningún divisor propio pasa de la mitad
            if (n % i == 0) suma += i;
        }
        return suma > n;
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Declaramos los casos de prueba y lo que esperamos
        int[] casos = {12, 18, 20, 6, 7, 945};
        boolean[] esperado = {true, true, true, false, false, true};
        int fallos = 0;

        // Recorremos los casos y comparamos
        System.out.println("---NÚMEROS ABUNDANTES---");
        for (int i = 0; i < casos.length; i++) {
            boolean r = esAbundante(casos[i]);
            System.out.println(casos[i] + " -> " + r);
            if (r != esperado[i]) fallos++;
        }

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
