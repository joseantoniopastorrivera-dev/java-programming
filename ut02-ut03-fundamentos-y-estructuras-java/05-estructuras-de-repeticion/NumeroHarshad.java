//Autor: JAPR
//Fecha: 15/Dic/2026
//Realiza un programa que diga si un número es de Harshad, es decir, si es divisible entre la suma de sus cifras.
//Por ejemplo, 18 es de Harshad porque 1 + 8 = 9 y 18 es divisible entre 9.

//Nombre de la clase
public class NumeroHarshad {

    // Método que comprueba si un número es de Harshad
    static boolean esHarshad(int n) {
        int suma = 0;
        int copia = n; // Trabajamos con una copia para no perder el número original
        while (copia > 0) {
            suma += copia % 10;
            copia /= 10;
        }
        return suma > 0 && n % suma == 0;
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Declaramos los casos de prueba y lo que esperamos
        int[] casos = {18, 21, 19, 1729, 11};
        boolean[] esperado = {true, true, false, true, false};
        int fallos = 0;

        // Recorremos los casos y comparamos
        System.out.println("---NÚMEROS DE HARSHAD---");
        for (int i = 0; i < casos.length; i++) {
            boolean r = esHarshad(casos[i]);
            System.out.println(casos[i] + " -> " + r);
            if (r != esperado[i]) fallos++;
        }

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
