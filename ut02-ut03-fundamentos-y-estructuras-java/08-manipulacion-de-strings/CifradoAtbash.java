//Autor: JAPR
//Fecha: 06/Dic/2026
//Escribe un programa que cifre un texto con el cifrado Atbash: la "a" se cambia por la "z", la "b" por la "y"...
//Se respetan mayúsculas y minúsculas, y lo que no es una letra del alfabeto inglés se deja igual.
//Ejemplo: "Hola, mundo" -> "Sloz, nfmwl". Cifrar dos veces devuelve el texto original.

//Nombre de la clase
public class CifradoAtbash {

    // MÉTODO QUE CIFRA (Y DESCIFRA, PORQUE ES LA MISMA OPERACIÓN)
    static String atbash(String texto) {
        // StringBuilder para no crear un String nuevo en cada vuelta
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < texto.length(); i++) {
            char c = texto.charAt(i);
            if (c >= 'a' && c <= 'z') {
                // 'a' + 'z' - c: la distancia desde la 'a' se convierte en distancia desde la 'z'
                sb.append((char) ('a' + 'z' - c));
            } else if (c >= 'A' && c <= 'Z') {
                sb.append((char) ('A' + 'Z' - c));
            } else {
                sb.append(c); // Espacios, signos y letras con tilde se quedan como están
            }
        }
        return sb.toString();
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Declaramos los textos de prueba y lo que debería salir
        String[] textos = {"Hola, mundo", "abcxyz", "ABC", "Año 2026", ""};
        String[] esperado = {"Sloz, nfmwl", "zyxcba", "ZYX", "Zñl 2026", ""};
        int fallos = 0;

        System.out.println("---CIFRADO ATBASH---");
        for (int i = 0; i < textos.length; i++) {
            String cifrado = atbash(textos[i]);
            System.out.println("\"" + textos[i] + "\" -> \"" + cifrado + "\"");
            if (!cifrado.equals(esperado[i])) {
                fallos++;
            }
            // Cifrar dos veces tiene que devolver el original
            if (!atbash(cifrado).equals(textos[i])) {
                fallos++;
            }
        }

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
