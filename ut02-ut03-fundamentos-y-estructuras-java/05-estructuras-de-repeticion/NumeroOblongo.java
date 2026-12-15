//Autor: JAPR
//Fecha: 15/Dic/2026
//Realiza un programa que diga si un número es oblongo, es decir, si es el producto de dos números
//consecutivos k * (k + 1). Por ejemplo, 12 = 3 * 4.

//Nombre de la clase
public class NumeroOblongo {

    // Método que comprueba si un número es oblongo
    static boolean esOblongo(int n) {
        for (int k = 1; k * (k + 1) <= n; k++) { // Paramos en cuanto el producto se pasa
            if (k * (k + 1) == n) return true;
        }
        return false;
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Declaramos los casos de prueba y lo que esperamos
        int[] casos = {2, 6, 7, 30, 31, 110};
        boolean[] esperado = {true, true, false, true, false, true};
        int fallos = 0;

        // Recorremos los casos y comparamos
        System.out.println("---NÚMEROS OBLONGOS---");
        for (int i = 0; i < casos.length; i++) {
            boolean r = esOblongo(casos[i]);
            System.out.println(casos[i] + " -> " + r);
            if (r != esperado[i]) fallos++;
        }

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
