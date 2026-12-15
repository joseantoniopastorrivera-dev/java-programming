//Autor: JAPR
//Fecha: 15/Dic/2026
//Realiza un programa que cuente las vocales de un texto, sin importar mayúsculas ni tildes.
//Por ejemplo, "murciélago" tiene las cinco vocales.

//Nombre de la clase
public class ContarVocales {

    // Método que cuenta las vocales
    static int contarVocales(String texto) {
        String vocales = "aeiouáéíóúü";
        int contador = 0;
        for (char c : texto.toLowerCase().toCharArray()) {
            if (vocales.indexOf(c) != -1) contador++; // indexOf devuelve -1 si el carácter no está en la cadena
        }
        return contador;
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Declaramos los casos de prueba y lo que esperamos
        String[] casos = {"Hola mundo", "xyz", "AEIOU", "murciélago"};
        int[] esperado = {4, 0, 5, 5};
        int fallos = 0;

        // Recorremos los casos y comparamos
        System.out.println("---CONTAR VOCALES---");
        for (int i = 0; i < casos.length; i++) {
            int r = contarVocales(casos[i]);
            System.out.println("\"" + casos[i] + "\" -> " + r);
            if (r != esperado[i]) fallos++;
        }

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
