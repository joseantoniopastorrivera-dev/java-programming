//Autor: JAPR
//Fecha: 15/Dic/2026
//Realiza un programa que calcule el factorial de un número con un bucle for.
//Usa long, porque a partir de 13! el resultado ya no cabe en un int.

//Nombre de la clase
public class FactorialIterativo {

    // Método que calcula el factorial
    static long factorial(int n) {
        long resultado = 1; // 0! vale 1, así que empezamos en 1
        for (int i = 2; i <= n; i++) {
            resultado *= i;
        }
        return resultado;
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Declaramos los casos de prueba y lo que esperamos
        int[] casos = {0, 1, 5, 10, 20};
        long[] esperado = {1, 1, 120, 3628800, 2432902008176640000L};
        int fallos = 0;

        // Recorremos los casos y comparamos
        System.out.println("---FACTORIAL---");
        for (int i = 0; i < casos.length; i++) {
            long r = factorial(casos[i]);
            System.out.println(casos[i] + "! = " + r);
            if (r != esperado[i]) fallos++;
        }

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
