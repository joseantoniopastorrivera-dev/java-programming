//Autor: JAPR
//Fecha: 15/Dic/2026
//Realiza un programa que quite todas las vocales de un texto, con tilde o sin ella,
//y deje el resto de caracteres tal cual.

//Nombre de la clase
public class QuitarVocales {

    // Método que quita las vocales
    static String quitarVocales(String texto) {
        StringBuilder sb = new StringBuilder();
        for (char c : texto.toCharArray()) {
            if ("aeiouáéíóúü".indexOf(Character.toLowerCase(c)) == -1) sb.append(c); // Miramos en minúscula pero copiamos el original
        }
        return sb.toString();
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Declaramos los casos de prueba y lo que esperamos
        String[] casos = {"Hola mundo", "aeiou", "xyz", "Árbol"};
        String[] esperado = {"Hl mnd", "", "xyz", "rbl"};
        int fallos = 0;

        // Recorremos los casos y comparamos
        System.out.println("---QUITAR VOCALES---");
        for (int i = 0; i < casos.length; i++) {
            String r = quitarVocales(casos[i]);
            System.out.println("\"" + casos[i] + "\" -> \"" + r + "\"");
            if (!r.equals(esperado[i])) fallos++;
        }

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
