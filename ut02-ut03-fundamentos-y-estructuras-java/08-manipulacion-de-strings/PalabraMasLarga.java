//Autor: JAPR
//Fecha: 15/Dic/2026
//Realiza un programa que encuentre la palabra más larga de una frase.
//Si hay empate, gana la primera.

//Nombre de la clase
public class PalabraMasLarga {

    // Método que busca la palabra más larga
    static String masLarga(String frase) {
        String mejor = "";
        for (String p : frase.split(" ")) { // split corta el texto por los espacios
            if (p.length() > mejor.length()) mejor = p;
        }
        return mejor;
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Declaramos los casos de prueba y lo que esperamos
        String[] casos = {"el programa funciona", "hola", "a bb ccc", ""};
        String[] esperado = {"programa", "hola", "ccc", ""};
        int fallos = 0;

        // Recorremos los casos y comparamos
        System.out.println("---PALABRA MÁS LARGA---");
        for (int i = 0; i < casos.length; i++) {
            String r = masLarga(casos[i]);
            System.out.println("\"" + casos[i] + "\" -> \"" + r + "\"");
            if (!r.equals(esperado[i])) fallos++;
        }

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
