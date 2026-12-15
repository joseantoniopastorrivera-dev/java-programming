//Autor: JAPR
//Fecha: 15/Dic/2026
//Realiza un programa que dé la vuelta a una cadena recorriéndola desde el final
//y compruebe que da lo mismo que StringBuilder.reverse.

//Nombre de la clase
public class InvertirCadena {

    // Método que invierte la cadena a mano
    static String invertir(String s) {
        StringBuilder sb = new StringBuilder(); // Con StringBuilder no creamos un String nuevo en cada vuelta
        for (int i = s.length() - 1; i >= 0; i--) {
            sb.append(s.charAt(i));
        }
        return sb.toString();
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Declaramos los casos de prueba y lo que esperamos
        String[] casos = {"hola", "", "a", "Java 8"};
        String[] esperado = {"aloh", "", "a", "8 avaJ"};
        int fallos = 0;

        // Recorremos los casos y comparamos
        System.out.println("---INVERTIR CADENA---");
        for (int i = 0; i < casos.length; i++) {
            String r = invertir(casos[i]);
            System.out.println("\"" + casos[i] + "\" -> \"" + r + "\"");
            if (!r.equals(esperado[i])) fallos++;
            if (!r.equals(new StringBuilder(casos[i]).reverse().toString())) fallos++;
        }

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
