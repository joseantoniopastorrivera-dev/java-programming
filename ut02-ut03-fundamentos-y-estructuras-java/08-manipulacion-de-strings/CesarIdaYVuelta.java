//Autor: JAPR
//Fecha: 15/Dic/2026
//Realiza un programa que cifre un texto con el cifrado César: cada letra se desplaza n posiciones
//en el abecedario inglés, dando la vuelta al llegar a la z. Lo que no es letra se queda igual.

//Nombre de la clase
public class CesarIdaYVuelta {

    // Método que cifra el texto
    static String cifrar(String texto, int n) {
        StringBuilder sb = new StringBuilder();
        for (char c : texto.toCharArray()) {
            if (c >= 'a' && c <= 'z') sb.append((char) ('a' + (c - 'a' + n) % 26)); // El % 26 da la vuelta al abecedario
            else if (c >= 'A' && c <= 'Z') sb.append((char) ('A' + (c - 'A' + n) % 26));
            else sb.append(c);
        }
        return sb.toString();
    }

    // Método que descifra: desplazar 26 - n es deshacer el desplazamiento n
    static String descifrar(String texto, int n) {
        return cifrar(texto, 26 - n);
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Declaramos los casos de prueba y lo que esperamos
        String[] casos = {"abc", "xyz", "Hola, Mundo"};
        int[] desplazamientos = {1, 3, 5};
        String[] esperado = {"bcd", "abc", "Mtqf, Rzsit"};
        int fallos = 0;

        // Recorremos los casos y comparamos
        System.out.println("---CIFRADO CÉSAR---");
        for (int i = 0; i < casos.length; i++) {
            String r = cifrar(casos[i], desplazamientos[i]);
            System.out.println(casos[i] + " -> " + r);
            if (!r.equals(esperado[i])) fallos++; // Los String se comparan con equals, no con ==
            if (!descifrar(r, desplazamientos[i]).equals(casos[i])) fallos++;
        }

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
