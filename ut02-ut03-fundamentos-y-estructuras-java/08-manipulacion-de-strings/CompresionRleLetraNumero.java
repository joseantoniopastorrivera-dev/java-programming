//Autor: JAPR
//Fecha: 15/Dic/2026
//Realiza un programa que comprima un texto con RLE: cada grupo de caracteres iguales seguidos
//se escribe como el carácter y cuántas veces se repite. "aaabccdddd" pasa a "a3b1c2d4".

//Nombre de la clase
public class CompresionRleLetraNumero {

    // Método que comprime el texto
    static String comprimir(String s) {
        StringBuilder sb = new StringBuilder();
        int i = 0;
        while (i < s.length()) {
            char c = s.charAt(i);
            int veces = 0;
            while (i < s.length() && s.charAt(i) == c) { // Avanzamos mientras se repita el carácter
                veces++;
                i++;
            }
            sb.append(c).append(veces);
        }
        return sb.toString();
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Declaramos los casos de prueba y lo que esperamos
        String[] casos = {"aaabccdddd", "", "abc", "zzzzzzzzzzzz"};
        String[] esperado = {"a3b1c2d4", "", "a1b1c1", "z12"};
        int fallos = 0;

        // Recorremos los casos y comparamos
        System.out.println("---COMPRESIÓN RLE---");
        for (int i = 0; i < casos.length; i++) {
            String r = comprimir(casos[i]);
            System.out.println("\"" + casos[i] + "\" -> \"" + r + "\"");
            if (!r.equals(esperado[i])) fallos++;
        }

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
