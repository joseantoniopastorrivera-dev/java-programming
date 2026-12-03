//Autor: JAPR
//Fecha: 03/Dic/2026
//Escribe un programa que diga si una frase es un pangrama: si contiene todas las letras del alfabeto
//español (a-z más la ñ). Las vocales con tilde cuentan como la vocal sin tilde. Si no es pangrama,
//muestra las letras que faltan.

//Nombre de la clase
public class Pangrama {

    // Alfabeto con el que comparamos (27 letras)
    static final String ALFABETO = "abcdefghijklmnñopqrstuvwxyz";

    // MÉTODO QUE QUITA LAS TILDES
    static char sinTilde(char c) {
        switch (c) {
            case 'á': return 'a';
            case 'é': return 'e';
            case 'í': return 'i';
            case 'ó': return 'o';
            case 'ú': case 'ü': return 'u';
            default: return c;
        }
    }

    // MÉTODO QUE DEVUELVE LAS LETRAS QUE FALTAN
    static String letrasQueFaltan(String frase) {
        // Marcamos en un array qué letras del alfabeto hemos visto
        boolean[] vista = new boolean[ALFABETO.length()];
        String texto = frase.toLowerCase();
        for (int i = 0; i < texto.length(); i++) {
            int pos = ALFABETO.indexOf(sinTilde(texto.charAt(i)));
            if (pos != -1) {
                vista[pos] = true; // Si no es letra, indexOf da -1 y la ignoramos
            }
        }
        // Juntamos las letras que no se han visto
        StringBuilder faltan = new StringBuilder();
        for (int i = 0; i < vista.length; i++) {
            if (!vista[i]) {
                faltan.append(ALFABETO.charAt(i));
            }
        }
        return faltan.toString();
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Declaramos las frases de prueba
        String[] frases = {
            "El veloz murciélago hindú comía feliz cardillo y kiwi. La cigüeña tocaba el saxofón detrás del palenque de paja.",
            "Hola mundo",
            "Jovencillo emponzoñado de whisky, ¡qué figurota exhibe!"
        };

        // Comprobamos cada frase
        System.out.println("---PANGRAMAS---");
        for (String f : frases) {
            String faltan = letrasQueFaltan(f);
            if (faltan.isEmpty()) {
                System.out.println("Es pangrama: " + f);
            } else {
                System.out.println("No es pangrama, faltan [" + faltan + "]: " + f);
            }
        }

        // Veredicto final
        boolean ok = letrasQueFaltan(frases[0]).isEmpty() && letrasQueFaltan(frases[2]).isEmpty()
                && letrasQueFaltan(frases[1]).equals("bcefgijkñpqrstvwxyz");
        System.out.println(ok ? "Todas las pruebas correctas" : "Hay fallos");
    }
}
