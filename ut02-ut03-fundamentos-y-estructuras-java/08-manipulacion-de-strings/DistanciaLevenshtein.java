//Autor: JAPR
//Fecha: 06/Dic/2026
//Escribe un programa que calcule la distancia de Levenshtein entre dos palabras: el mínimo de letras
//que hay que insertar, borrar o cambiar para pasar de una a otra.
//Ejemplo: "gato" -> "pato" es 1 (cambiar la g) y "casa" -> "calle" es 3.

//Nombre de la clase
public class DistanciaLevenshtein {

    // MÉTODO QUE CALCULA LA DISTANCIA CON UNA TABLA
    static int distancia(String a, String b) {
        // d[i][j] = distancia entre las i primeras letras de a y las j primeras de b
        int[][] d = new int[a.length() + 1][b.length() + 1];
        // Pasar de "" a una palabra de j letras cuesta j inserciones (y al revés, i borrados)
        for (int i = 0; i <= a.length(); i++) d[i][0] = i;
        for (int j = 0; j <= b.length(); j++) d[0][j] = j;

        for (int i = 1; i <= a.length(); i++) {
            for (int j = 1; j <= b.length(); j++) {
                // Si las letras coinciden no cuesta nada; si no, cuesta un cambio
                int coste = a.charAt(i - 1) == b.charAt(j - 1) ? 0 : 1;
                int borrar = d[i - 1][j] + 1;
                int insertar = d[i][j - 1] + 1;
                int cambiar = d[i - 1][j - 1] + coste;
                // Nos quedamos con la operación más barata
                d[i][j] = Math.min(Math.min(borrar, insertar), cambiar);
            }
        }
        return d[a.length()][b.length()];
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Declaramos las parejas de prueba y lo que debería salir
        String[][] parejas = {{"gato", "pato"}, {"casa", "calle"}, {"", "hola"}, {"java", "java"},
            {"kitten", "sitting"}, {"programa", "programar"}};
        int[] esperado = {1, 3, 4, 0, 3, 1};
        int fallos = 0;

        System.out.println("---DISTANCIA DE LEVENSHTEIN---");
        for (int i = 0; i < parejas.length; i++) {
            int r = distancia(parejas[i][0], parejas[i][1]);
            System.out.println("\"" + parejas[i][0] + "\" -> \"" + parejas[i][1] + "\": " + r);
            if (r != esperado[i]) fallos++;
            // La distancia es simétrica: de b a a cuesta lo mismo
            if (distancia(parejas[i][1], parejas[i][0]) != r) fallos++;
        }

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
