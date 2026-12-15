//Autor: JAPR
//Fecha: 15/Dic/2026
//Realiza un programa que diga si un número es deficiente, es decir, si la suma de sus divisores propios
//es menor que él. Por ejemplo, 8 es deficiente porque 1 + 2 + 4 = 7.

//Nombre de la clase
public class NumeroDeficiente {

    // Método que comprueba si un número es deficiente
    static boolean esDeficiente(int n) {
        int suma = 0;
        for (int i = 1; i <= n / 2; i++) {
            if (n % i == 0) suma += i;
        }
        return suma < n; // El 1 no tiene divisores propios, así que suma 0 y es deficiente
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Declaramos los casos de prueba y lo que esperamos
        int[] casos = {1, 8, 6, 12, 13};
        boolean[] esperado = {true, true, false, false, true};
        int fallos = 0;

        // Recorremos los casos y comparamos
        System.out.println("---NÚMEROS DEFICIENTES---");
        for (int i = 0; i < casos.length; i++) {
            boolean r = esDeficiente(casos[i]);
            System.out.println(casos[i] + " -> " + r);
            if (r != esperado[i]) fallos++;
        }

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
