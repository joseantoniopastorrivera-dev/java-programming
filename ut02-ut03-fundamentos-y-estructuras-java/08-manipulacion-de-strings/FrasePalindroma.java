//Autor: JAPR
//Fecha: 15/Dic/2026
//Realiza un programa que diga si una frase es palíndroma, sin tener en cuenta espacios ni mayúsculas.
//Por ejemplo, "Anita lava la tina" se lee igual al revés.

//Nombre de la clase
public class FrasePalindroma {

    // Método que comprueba si la frase es palíndroma
    static boolean esPalindroma(String frase) {
        String limpia = frase.replace(" ", "").toLowerCase();
        int i = 0;
        int j = limpia.length() - 1;
        while (i < j) { // Comparamos desde los dos extremos hacia el centro
            if (limpia.charAt(i) != limpia.charAt(j)) return false;
            i++;
            j--;
        }
        return true;
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Declaramos los casos de prueba y lo que esperamos
        String[] casos = {"Anita lava la tina", "hola", "", "A ti no bonita"};
        boolean[] esperado = {true, false, true, true};
        int fallos = 0;

        // Recorremos los casos y comparamos
        System.out.println("---FRASES PALÍNDROMAS---");
        for (int i = 0; i < casos.length; i++) {
            boolean r = esPalindroma(casos[i]);
            System.out.println("\"" + casos[i] + "\" -> " + r);
            if (r != esperado[i]) fallos++;
        }

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
