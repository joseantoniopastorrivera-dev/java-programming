//Autor: JAPR
//Fecha: 15/Dic/2026
//Realiza un programa que encuentre el primer carácter de un texto que no se repite.
//Si todos se repiten, devuelve '-'.

//Nombre de la clase
public class PrimeraNoRepetida {

    // Método que busca el primer carácter sin repetir
    static char primeraNoRepetida(String s) {
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (s.indexOf(c) == s.lastIndexOf(c)) return c; // Si la primera y la última aparición coinciden, solo está una vez
        }
        return '-';
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Declaramos los casos de prueba y lo que esperamos
        String[] casos = {"aabbcdd", "swiss", "aabb", "x"};
        char[] esperado = {'c', 'w', '-', 'x'};
        int fallos = 0;

        // Recorremos los casos y comparamos
        System.out.println("---PRIMERA NO REPETIDA---");
        for (int i = 0; i < casos.length; i++) {
            char r = primeraNoRepetida(casos[i]);
            System.out.println("\"" + casos[i] + "\" -> '" + r + "'");
            if (r != esperado[i]) fallos++;
        }

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
