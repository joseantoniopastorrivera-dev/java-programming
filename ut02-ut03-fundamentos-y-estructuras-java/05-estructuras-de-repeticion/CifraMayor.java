//Autor: JAPR
//Fecha: 15/Dic/2026
//Realiza un programa que encuentre la cifra más grande de un número entero positivo.
//Por ejemplo, la cifra mayor de 1928 es 9.

//Nombre de la clase
public class CifraMayor {

    // Método que busca la cifra mayor
    static int cifraMayor(int n) {
        int mayor = 0;
        while (n > 0) {
            if (n % 10 > mayor) mayor = n % 10;
            n /= 10;
        }
        return mayor; // Si n es 0 no entramos en el bucle y devolvemos 0, que es correcto
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Declaramos los casos de prueba y lo que esperamos
        int[] casos = {0, 5, 1928, 3013};
        int[] esperado = {0, 5, 9, 3};
        int fallos = 0;

        // Recorremos los casos y comparamos
        System.out.println("---CIFRA MAYOR---");
        for (int i = 0; i < casos.length; i++) {
            int r = cifraMayor(casos[i]);
            System.out.println(casos[i] + " -> " + r);
            if (r != esperado[i]) fallos++;
        }

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
