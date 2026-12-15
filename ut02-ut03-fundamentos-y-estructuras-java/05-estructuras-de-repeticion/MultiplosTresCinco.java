//Autor: JAPR
//Fecha: 15/Dic/2026
//Realiza un programa que sume todos los múltiplos de 3 o de 5 menores que un número.
//Por ejemplo, por debajo de 10 están 3, 5, 6 y 9, que suman 23.

//Nombre de la clase
public class MultiplosTresCinco {

    // Método que suma los múltiplos de 3 o 5
    static int sumaMultiplos(int limite) {
        int suma = 0;
        for (int i = 1; i < limite; i++) {
            if (i % 3 == 0 || i % 5 == 0) suma += i; // Con || el 15 solo se suma una vez
        }
        return suma;
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Declaramos los casos de prueba y lo que esperamos
        int[] casos = {10, 1, 16, 1000};
        int[] esperado = {23, 0, 60, 233168};
        int fallos = 0;

        // Recorremos los casos y comparamos
        System.out.println("---MÚLTIPLOS DE 3 O 5---");
        for (int i = 0; i < casos.length; i++) {
            int r = sumaMultiplos(casos[i]);
            System.out.println("Por debajo de " + casos[i] + " -> " + r);
            if (r != esperado[i]) fallos++;
        }

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
