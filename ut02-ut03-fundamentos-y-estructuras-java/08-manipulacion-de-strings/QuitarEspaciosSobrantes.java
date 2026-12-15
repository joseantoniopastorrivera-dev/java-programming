//Autor: JAPR
//Fecha: 15/Dic/2026
//Realiza un programa que quite los espacios del principio y del final de un texto y deje
//un solo espacio entre palabras. Hazlo recorriendo los caracteres, sin expresiones regulares.

//Nombre de la clase
public class QuitarEspaciosSobrantes {

    // Método que limpia los espacios
    static String limpiar(String texto) {
        StringBuilder sb = new StringBuilder();
        for (char c : texto.trim().toCharArray()) { // trim quita los espacios de los extremos
            boolean anteriorEsEspacio = sb.length() > 0 && sb.charAt(sb.length() - 1) == ' ';
            if (c != ' ' || !anteriorEsEspacio) sb.append(c); // Solo añadimos un espacio si el anterior no lo era
        }
        return sb.toString();
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Declaramos los casos de prueba y lo que esperamos
        String[] casos = {"  hola   mundo  ", "a", "   ", "uno dos  tres"};
        String[] esperado = {"hola mundo", "a", "", "uno dos tres"};
        int fallos = 0;

        // Recorremos los casos y comparamos
        System.out.println("---QUITAR ESPACIOS SOBRANTES---");
        for (int i = 0; i < casos.length; i++) {
            String r = limpiar(casos[i]);
            System.out.println("\"" + casos[i] + "\" -> \"" + r + "\"");
            if (!r.equals(esperado[i])) fallos++;
        }

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
