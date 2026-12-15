//Autor: JAPR
//Fecha: 15/Dic/2026
//Realiza un programa que cuente cuántas cifras tiene un número entero positivo.
//Usa un do-while para que el 0 cuente como una cifra.

//Nombre de la clase
public class ContarCifras {

    // Método que cuenta las cifras
    static int contarCifras(int n) {
        int cifras = 0;
        do {
            cifras++;
            n /= 10;
        } while (n > 0); // El do-while da al menos una vuelta, por eso el 0 tiene una cifra
        return cifras;
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Declaramos los casos de prueba y lo que esperamos
        int[] casos = {0, 9, 10, 12345, 1000000};
        int[] esperado = {1, 1, 2, 5, 7};
        int fallos = 0;

        // Recorremos los casos y comparamos
        System.out.println("---CONTAR CIFRAS---");
        for (int i = 0; i < casos.length; i++) {
            int r = contarCifras(casos[i]);
            System.out.println(casos[i] + " -> " + r + " cifras");
            if (r != esperado[i]) fallos++;
        }

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
