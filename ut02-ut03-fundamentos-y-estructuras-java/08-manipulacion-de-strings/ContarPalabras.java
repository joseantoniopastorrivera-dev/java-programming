//Autor: JAPR
//Fecha: 15/Dic/2026
//Realiza un programa que cuente las palabras de un texto, aunque haya varios espacios seguidos
//o espacios al principio y al final. Una palabra empieza donde una letra sigue a un espacio.

//Nombre de la clase
public class ContarPalabras {

    // Método que cuenta las palabras
    static int contarPalabras(String texto) {
        int palabras = 0;
        boolean dentro = false; // Indica si estamos dentro de una palabra
        for (char c : texto.toCharArray()) {
            if (c != ' ' && !dentro) {
                palabras++; // Empieza una palabra nueva
                dentro = true;
            } else if (c == ' ') {
                dentro = false;
            }
        }
        return palabras;
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Declaramos los casos de prueba y lo que esperamos
        String[] casos = {"hola mundo", "  uno  dos tres ", "", "   ", "palabra"};
        int[] esperado = {2, 3, 0, 0, 1};
        int fallos = 0;

        // Recorremos los casos y comparamos
        System.out.println("---CONTAR PALABRAS---");
        for (int i = 0; i < casos.length; i++) {
            int r = contarPalabras(casos[i]);
            System.out.println("\"" + casos[i] + "\" -> " + r);
            if (r != esperado[i]) fallos++;
        }

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
