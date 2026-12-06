//Autor: JAPR
//Fecha: 06/Dic/2026
//Escribe un programa que encuentre la subcadena común más larga de dos textos (letras seguidas).
//Si hay varias igual de largas, se devuelve la primera que aparece en el primer texto.
//Ejemplo: "programación" y "gramática" comparten "gram".

//Nombre de la clase
public class SubcadenaComunMasLarga {

    // MÉTODO QUE BUSCA LA SUBCADENA COMÚN MÁS LARGA
    static String masLarga(String a, String b) {
        String mejor = "";
        // Probamos cada posición de inicio en a
        for (int i = 0; i < a.length(); i++) {
            // Y cada final, empezando por los que darían algo más largo que lo que ya tenemos
            for (int j = a.length(); j > i + mejor.length(); j--) {
                String trozo = a.substring(i, j);
                if (b.contains(trozo)) {
                    mejor = trozo; // Es más largo que el anterior seguro, por cómo empieza el bucle
                    break;         // Los finales siguientes darían trozos más cortos
                }
            }
        }
        return mejor;
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Declaramos las parejas de prueba y lo que debería salir
        String[][] parejas = {{"programación", "gramática"}, {"abcdef", "zcdemn"}, {"hola", "xyz"},
            {"mesa", "mesa"}, {"abab", "baba"}, {"", "algo"}};
        String[] esperado = {"gram", "cde", "", "mesa", "aba", ""};
        int fallos = 0;

        System.out.println("---SUBCADENA COMÚN MÁS LARGA---");
        for (int i = 0; i < parejas.length; i++) {
            String r = masLarga(parejas[i][0], parejas[i][1]);
            System.out.println("\"" + parejas[i][0] + "\" y \"" + parejas[i][1] + "\" -> \"" + r + "\"");
            if (!r.equals(esperado[i])) fallos++;
        }

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
