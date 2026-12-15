//Autor: JAPR
//Fecha: 15/Dic/2026
//Realiza un programa que cuente las consonantes de un texto: letras que no son vocales.
//La ñ cuenta como consonante y las vocales con tilde siguen siendo vocales.

//Nombre de la clase
public class ContarConsonantes {

    // Método que cuenta las consonantes
    static int contarConsonantes(String texto) {
        int contador = 0;
        for (char c : texto.toLowerCase().toCharArray()) {
            if (Character.isLetter(c) && "aeiouáéíóúü".indexOf(c) == -1) contador++; // Es letra y no es vocal
        }
        return contador;
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Declaramos los casos de prueba y lo que esperamos
        String[] casos = {"Hola mundo", "aeiou", "España", ""};
        int[] esperado = {5, 0, 3, 0};
        int fallos = 0;

        // Recorremos los casos y comparamos
        System.out.println("---CONTAR CONSONANTES---");
        for (int i = 0; i < casos.length; i++) {
            int r = contarConsonantes(casos[i]);
            System.out.println("\"" + casos[i] + "\" -> " + r);
            if (r != esperado[i]) fallos++;
        }

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
