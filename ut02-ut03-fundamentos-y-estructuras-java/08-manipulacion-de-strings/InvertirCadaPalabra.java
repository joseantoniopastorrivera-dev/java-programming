//Autor: JAPR
//Fecha: 15/Dic/2026
//Realiza un programa que dé la vuelta a cada palabra de una frase sin cambiar el orden de las palabras.
//Por ejemplo, "hola mundo" pasa a "aloh odnum".

//Nombre de la clase
public class InvertirCadaPalabra {

    // Método que invierte cada palabra
    static String invertirPalabras(String frase) {
        String[] palabras = frase.split(" ");
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < palabras.length; i++) {
            if (i > 0) sb.append(' '); // Separamos con un espacio salvo antes de la primera
            sb.append(new StringBuilder(palabras[i]).reverse());
        }
        return sb.toString();
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Declaramos los casos de prueba y lo que esperamos
        String[] casos = {"hola mundo", "a", "Java es top"};
        String[] esperado = {"aloh odnum", "a", "avaJ se pot"};
        int fallos = 0;

        // Recorremos los casos y comparamos
        System.out.println("---INVERTIR CADA PALABRA---");
        for (int i = 0; i < casos.length; i++) {
            String r = invertirPalabras(casos[i]);
            System.out.println("\"" + casos[i] + "\" -> \"" + r + "\"");
            if (!r.equals(esperado[i])) fallos++;
        }

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
