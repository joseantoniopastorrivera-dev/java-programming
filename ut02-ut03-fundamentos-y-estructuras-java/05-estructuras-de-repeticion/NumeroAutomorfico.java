//Autor: JAPR
//Fecha: 15/Dic/2026
//Realiza un programa que diga si un número es automórfico, es decir, si su cuadrado termina en él mismo.
//Por ejemplo, 76 es automórfico porque 76 * 76 = 5776.

//Nombre de la clase
public class NumeroAutomorfico {

    // Método que comprueba si un número es automórfico
    static boolean esAutomorfico(int n) {
        long cuadrado = (long) n * n; // Pasamos a long para que el cuadrado no se desborde
        int divisor = 1;
        while (divisor <= n) divisor *= 10; // Buscamos la potencia de 10 con tantas cifras como n
        return cuadrado % divisor == n;
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Declaramos los casos de prueba y lo que esperamos
        int[] casos = {5, 6, 25, 76, 7, 376, 10};
        boolean[] esperado = {true, true, true, true, false, true, false};
        int fallos = 0;

        // Recorremos los casos y comparamos
        System.out.println("---NÚMEROS AUTOMÓRFICOS---");
        for (int i = 0; i < casos.length; i++) {
            boolean r = esAutomorfico(casos[i]);
            System.out.println(casos[i] + " -> " + r);
            if (r != esperado[i]) fallos++;
        }

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
