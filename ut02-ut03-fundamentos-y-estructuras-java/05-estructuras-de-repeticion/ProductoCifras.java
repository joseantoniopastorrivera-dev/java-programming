//Autor: JAPR
//Fecha: 15/Dic/2026
//Realiza un programa que multiplique las cifras de un número entero positivo.
//Por ejemplo, las cifras de 123 dan 1 * 2 * 3 = 6.

//Nombre de la clase
public class ProductoCifras {

    // Método que multiplica las cifras
    static int productoCifras(int n) {
        int producto = 1; // Empezamos en 1 y no en 0, que anularía la multiplicación
        do {
            producto *= n % 10;
            n /= 10;
        } while (n > 0);
        return producto;
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Declaramos los casos de prueba y lo que esperamos
        int[] casos = {123, 999, 105, 7};
        int[] esperado = {6, 729, 0, 7};
        int fallos = 0;

        // Recorremos los casos y comparamos
        System.out.println("---PRODUCTO DE CIFRAS---");
        for (int i = 0; i < casos.length; i++) {
            int r = productoCifras(casos[i]);
            System.out.println(casos[i] + " -> " + r);
            if (r != esperado[i]) fallos++;
        }

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
