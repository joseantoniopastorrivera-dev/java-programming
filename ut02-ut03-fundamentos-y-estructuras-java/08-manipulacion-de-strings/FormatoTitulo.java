//Autor: JAPR
//Fecha: 03/Dic/2026
//Escribe un programa que ponga una frase en "formato título": la primera letra de cada palabra en
//mayúscula y el resto en minúscula, salvo las palabras cortas (de, del, la, el, y, en, a, los, las)
//que van en minúscula si no son la primera. También quita los espacios sobrantes.
//Ejemplo: "  EL señor   de LOS anillos " -> "El Señor de los Anillos".

//Nombre de la clase
public class FormatoTitulo {

    // Palabras que se quedan en minúscula (las rodeamos de espacios para buscar la palabra entera)
    static final String MENORES = " de del la el y en a los las ";

    // MÉTODO QUE CAPITALIZA UNA PALABRA
    static String capitalizar(String p) {
        // substring(0, 1) es la primera letra y substring(1) el resto
        return p.substring(0, 1).toUpperCase() + p.substring(1).toLowerCase();
    }

    // MÉTODO QUE APLICA EL FORMATO
    static String aTitulo(String frase) {
        if (frase.trim().isEmpty()) {
            return ""; // Sin palabras no hay nada que capitalizar (split daría [""] y substring fallaría)
        }
        String[] palabras = frase.trim().split("\\s+");
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < palabras.length; i++) {
            String p = palabras[i].toLowerCase();
            // La primera palabra siempre va en mayúscula; las demás, solo si no son "menores"
            if (i > 0 && MENORES.contains(" " + p + " ")) {
                sb.append(p);
            } else {
                sb.append(capitalizar(p));
            }
            if (i < palabras.length - 1) {
                sb.append(' ');
            }
        }
        return sb.toString();
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Declaramos los títulos de prueba
        String[] entradas = {"  EL señor   de LOS anillos ", "la casa de papel", "cien años de soledad",
            "a", "   "};
        String[] esperado = {"El Señor de los Anillos", "La Casa de Papel", "Cien Años de Soledad", "A", ""};
        int fallos = 0;

        // Aplicamos el formato y comparamos
        System.out.println("---FORMATO TÍTULO---");
        for (int i = 0; i < entradas.length; i++) {
            String r = aTitulo(entradas[i]);
            System.out.println("\"" + entradas[i] + "\" -> \"" + r + "\"");
            if (!r.equals(esperado[i])) {
                fallos++;
            }
        }

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
