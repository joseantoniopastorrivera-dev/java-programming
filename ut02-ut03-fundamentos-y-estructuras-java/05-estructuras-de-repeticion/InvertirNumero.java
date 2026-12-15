//Autor: JAPR
//Fecha: 15/Dic/2026
//Realiza un programa que dé la vuelta a las cifras de un número: 123 pasa a ser 321.
//Los ceros del final desaparecen al darle la vuelta: 1200 pasa a ser 21.

//Nombre de la clase
public class InvertirNumero {

    // Método que invierte las cifras
    static int invertir(int n) {
        int resultado = 0;
        while (n > 0) {
            resultado = resultado * 10 + n % 10; // Desplazamos lo que llevamos y metemos la última cifra
            n /= 10;
        }
        return resultado;
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Declaramos los casos de prueba y lo que esperamos
        int[] casos = {123, 1200, 7, 90501};
        int[] esperado = {321, 21, 7, 10509};
        int fallos = 0;

        // Recorremos los casos y comparamos
        System.out.println("---INVERTIR NÚMERO---");
        for (int i = 0; i < casos.length; i++) {
            int r = invertir(casos[i]);
            System.out.println(casos[i] + " -> " + r);
            if (r != esperado[i]) fallos++;
        }

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
