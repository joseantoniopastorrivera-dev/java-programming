//Autor: JAPR
//Fecha: 15/Dic/2026
//Realiza un programa que diga si un número es perfecto, es decir, si es igual a la suma de sus divisores
//propios (todos menos él mismo). Por ejemplo, 6 = 1 + 2 + 3 es perfecto.

//Nombre de la clase
public class NumeroPerfecto {

    // Método que comprueba si un número es perfecto
    static boolean esPerfecto(int n) {
        int suma = 0;
        for (int i = 1; i <= n / 2; i++) { // Llegamos solo a la mitad porque no hay divisores propios mayores
            if (n % i == 0) suma += i;
        }
        return n > 1 && suma == n;
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Declaramos los casos de prueba y lo que esperamos
        int[] casos = {6, 28, 12, 496, 1, 8128};
        boolean[] esperado = {true, true, false, true, false, true};
        int fallos = 0;

        // Recorremos los casos y comparamos
        System.out.println("---NÚMEROS PERFECTOS---");
        for (int i = 0; i < casos.length; i++) {
            boolean r = esPerfecto(casos[i]);
            System.out.println(casos[i] + " -> " + r);
            if (r != esperado[i]) fallos++;
        }

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
