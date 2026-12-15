//Autor: JAPR
//Fecha: 15/Dic/2026
//Realiza un programa que diga si un número es triangular, es decir, si se puede escribir como
//1 + 2 + 3 + ... + k para algún k. Por ejemplo, 10 = 1 + 2 + 3 + 4.

//Nombre de la clase
public class NumerosTriangulares {

    // Método que comprueba si un número es triangular
    static boolean esTriangular(int n) {
        int suma = 0;
        int k = 1;
        while (suma < n) { // Vamos sumando hasta alcanzar o pasarnos del número
            suma += k;
            k++;
        }
        return suma == n && n > 0;
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Declaramos los casos de prueba y lo que esperamos
        int[] casos = {1, 3, 6, 10, 11, 55, 56};
        boolean[] esperado = {true, true, true, true, false, true, false};
        int fallos = 0;

        // Recorremos los casos y comparamos
        System.out.println("---NÚMEROS TRIANGULARES---");
        for (int i = 0; i < casos.length; i++) {
            boolean r = esTriangular(casos[i]);
            System.out.println(casos[i] + " -> " + r);
            if (r != esperado[i]) fallos++;
        }

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
