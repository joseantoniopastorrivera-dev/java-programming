//Autor: JAPR
//Fecha: 06/Dic/2026
//Escribe un programa que forme el acrónimo de una frase con la inicial en mayúscula de cada palabra.
//Las palabras cortas de enlace ("de", "la", "y", "el", "los", "las", "del") no cuentan, salvo si son la primera.
//Ejemplo: "Organización de las Naciones Unidas" -> "ONU".

//Nombre de la clase
public class Acronimo {

    // Palabras que no aportan letra al acrónimo
    static final String[] ENLACES = {"de", "la", "y", "el", "los", "las", "del"};

    // MÉTODO QUE DICE SI UNA PALABRA ES DE ENLACE
    static boolean esEnlace(String palabra) {
        for (String e : ENLACES) {
            if (e.equalsIgnoreCase(palabra)) {
                return true;
            }
        }
        return false;
    }

    // MÉTODO QUE FORMA EL ACRÓNIMO
    static String acronimo(String frase) {
        // trim() quita los espacios de los extremos y split("\\s+") corta por uno o más espacios
        String limpia = frase.trim();
        if (limpia.isEmpty()) {
            return ""; // Sin esto, split devolvería [""] y charAt(0) fallaría
        }
        String[] palabras = limpia.split("\\s+");
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < palabras.length; i++) {
            // La primera palabra siempre cuenta, aunque sea de enlace ("La Liga" -> "LL")
            if (i == 0 || !esEnlace(palabras[i])) {
                sb.append(Character.toUpperCase(palabras[i].charAt(0)));
            }
        }
        return sb.toString();
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Declaramos las frases de prueba y lo que debería salir
        String[] frases = {"Organización de las Naciones Unidas", "  tecnologías   de la información  ",
            "La Liga", "Desarrollo de Aplicaciones Multiplataforma", "", "y"};
        String[] esperado = {"ONU", "TI", "LL", "DAM", "", "Y"};
        int fallos = 0;

        System.out.println("---ACRÓNIMOS---");
        for (int i = 0; i < frases.length; i++) {
            String resultado = acronimo(frases[i]);
            System.out.println("\"" + frases[i] + "\" -> " + resultado);
            if (!resultado.equals(esperado[i])) {
                fallos++;
            }
        }

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
