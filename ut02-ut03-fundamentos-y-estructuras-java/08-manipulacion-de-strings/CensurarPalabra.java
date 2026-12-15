//Autor: JAPR
//Fecha: 15/Dic/2026
//Realiza un programa que censure una palabra en un texto cambiándola por tantos asteriscos
//como letras tenga. Por ejemplo, "tonto" pasa a "*****".

//Nombre de la clase
public class CensurarPalabra {

    // Método que censura la palabra
    static String censurar(String texto, String palabra) {
        StringBuilder asteriscos = new StringBuilder();
        for (int i = 0; i < palabra.length(); i++) asteriscos.append('*'); // Un asterisco por letra
        return texto.replace(palabra, asteriscos.toString()); // replace cambia todas las apariciones
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Declaramos los casos de prueba y lo que esperamos
        String[] textos = {"no digas tonto, tonto", "hola", "mal y mal"};
        String[] palabras = {"tonto", "adios", "mal"};
        String[] esperado = {"no digas *****, *****", "hola", "*** y ***"};
        int fallos = 0;

        // Recorremos los casos y comparamos
        System.out.println("---CENSURAR PALABRA---");
        for (int i = 0; i < textos.length; i++) {
            String r = censurar(textos[i], palabras[i]);
            System.out.println("\"" + textos[i] + "\" -> \"" + r + "\"");
            if (!r.equals(esperado[i])) fallos++;
        }

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
