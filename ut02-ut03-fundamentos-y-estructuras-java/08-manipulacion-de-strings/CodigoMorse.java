//Autor: JAPR
//Fecha: 03/Dic/2026
//Realiza un programa que traduzca un texto a código Morse y de Morse a texto.
//Las letras se separan con un espacio y las palabras con " / ".
//Ejemplo: "SOS" -> "... --- ...". Comprueba que al traducir y deshacer la traducción sale el texto original.

//Nombre de la clase
public class CodigoMorse {

    // Tablas paralelas: la letra de la posición i se escribe con el código de la posición i
    static final String LETRAS = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
    static final String[] CODIGOS = {
        ".-", "-...", "-.-.", "-..", ".", "..-.", "--.", "....", "..", ".---", "-.-", ".-..", "--",
        "-.", "---", ".--.", "--.-", ".-.", "...", "-", "..-", "...-", ".--", "-..-", "-.--", "--..",
        "-----", ".----", "..---", "...--", "....-", ".....", "-....", "--...", "---..", "----."
    };

    // MÉTODO DE TEXTO A MORSE
    static String aMorse(String texto) {
        StringBuilder sb = new StringBuilder();
        // Separamos el texto en palabras por uno o más espacios
        String[] palabras = texto.trim().toUpperCase().split("\\s+");
        for (int p = 0; p < palabras.length; p++) {
            boolean primeraLetra = true; // Aún no hemos escrito ningún código de esta palabra
            // Traducimos cada letra de la palabra
            for (int i = 0; i < palabras[p].length(); i++) {
                int pos = LETRAS.indexOf(palabras[p].charAt(i));
                if (pos == -1) {
                    continue; // Ignoramos signos que no están en la tabla
                }
                if (primeraLetra) {
                    if (sb.length() > 0) {
                        sb.append(" / "); // Separador entre palabras, solo si ya hay una palabra escrita
                    }
                    primeraLetra = false;
                } else {
                    sb.append(' ');
                }
                sb.append(CODIGOS[pos]);
            }
        }
        return sb.toString();
    }

    // MÉTODO DE MORSE A TEXTO
    static String deMorse(String morse) {
        StringBuilder sb = new StringBuilder();
        // Primero partimos por palabras y luego cada palabra por letras
        String[] palabras = morse.trim().split(" / ");
        for (int p = 0; p < palabras.length; p++) {
            if (p > 0) {
                sb.append(' ');
            }
            for (String codigo : palabras[p].split(" ")) {
                // Buscamos el código en la tabla para saber qué letra es
                for (int i = 0; i < CODIGOS.length; i++) {
                    if (CODIGOS[i].equals(codigo)) {
                        sb.append(LETRAS.charAt(i));
                        break; // Lo hemos encontrado, salimos del bucle de búsqueda
                    }
                }
            }
        }
        return sb.toString();
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Declaramos los textos de prueba
        String[] textos = {"SOS", "Hola mundo", "DAM 2026"};
        int fallos = 0;

        // Traducimos en los dos sentidos
        System.out.println("---CÓDIGO MORSE---");
        for (String t : textos) {
            String m = aMorse(t);
            String vuelta = deMorse(m);
            System.out.println(t + " -> " + m + " -> " + vuelta);
            if (!vuelta.equals(t.toUpperCase())) {
                fallos++;
            }
        }
        if (!aMorse("SOS").equals("... --- ...")) {
            fallos++;
        }
        // Los signos que no están en la tabla no dejan espacios ni separadores de más
        if (!aMorse("¡Hola").equals(aMorse("Hola")) || !aMorse("hola , mundo").equals(aMorse("hola mundo"))) {
            fallos++;
        }

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
