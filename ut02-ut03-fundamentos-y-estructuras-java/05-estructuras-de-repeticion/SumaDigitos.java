//Autor: JAPR
//Fecha: 15/Dic/2026
//Realiza un programa que sume las cifras de un número entero positivo.
//Por ejemplo, las cifras de 123 suman 6.

//Nombre de la clase
public class SumaDigitos {

    // Método que suma las cifras de un número
    static int sumaCifras(int n) {
        int suma = 0;
        while (n > 0) {
            suma += n % 10; // El resto entre 10 nos da la última cifra
            n /= 10;        // Dividir entre 10 quita la última cifra
        }
        return suma;
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Declaramos los casos de prueba y lo que esperamos
        int[] casos = {0, 7, 123, 9999, 1005};
        int[] esperado = {0, 7, 6, 36, 6};
        int fallos = 0;

        // Recorremos los casos y comparamos
        System.out.println("---SUMA DE CIFRAS---");
        for (int i = 0; i < casos.length; i++) {
            int r = sumaCifras(casos[i]);
            System.out.println(casos[i] + " -> " + r);
            if (r != esperado[i]) fallos++;
        }

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
