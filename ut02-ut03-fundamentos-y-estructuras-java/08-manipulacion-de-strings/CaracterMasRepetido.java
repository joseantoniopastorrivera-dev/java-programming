//Autor: JAPR
//Fecha: 15/Dic/2026
//Realiza un programa que diga qué carácter se repite más en un texto, sin contar los espacios.
//Si hay empate, gana el que aparece antes.

//Nombre de la clase
public class CaracterMasRepetido {

    // Método que busca el carácter más repetido
    static char masRepetido(String s) {
        char mejor = ' ';
        int maximo = 0;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == ' ') continue; // Saltamos los espacios
            int veces = 0;
            for (int j = 0; j < s.length(); j++) {
                if (s.charAt(j) == c) veces++;
            }
            if (veces > maximo) { // Con > estricto, en un empate se queda el primero
                maximo = veces;
                mejor = c;
            }
        }
        return mejor;
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Declaramos los casos de prueba y lo que esperamos
        String[] casos = {"programacion", "hola", "aabbb", "x y x"};
        char[] esperado = {'r', 'h', 'b', 'x'};
        int fallos = 0;

        // Recorremos los casos y comparamos
        System.out.println("---CARÁCTER MÁS REPETIDO---");
        for (int i = 0; i < casos.length; i++) {
            char r = masRepetido(casos[i]);
            System.out.println("\"" + casos[i] + "\" -> '" + r + "'");
            if (r != esperado[i]) fallos++;
        }

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
