//Autor: JAPR
//Fecha: 28/Nov/2026
//Realiza un programa que compruebe si una frase es palíndroma ignorando espacios, signos, mayúsculas y tildes
//("Dábale arroz a la zorra el abad"), que invierta cada palabra de una frase y que busque el palíndromo
//más largo dentro de un texto.

//Importamos Normalizer, que nos permite separar las tildes de las letras
import java.text.Normalizer;

//Nombre de la clase
public class Palindromos {

    // MÉTODO PARA NORMALIZAR
    // Dejamos solo letras y números, en minúsculas y sin tildes
    static String normalizar(String texto) {
        // NFD descompone "á" en "a" + tilde, y la regex \\p{M} borra esas marcas (tildes, diéresis)
        String sinTildes = Normalizer.normalize(texto, Normalizer.Form.NFD).replaceAll("\\p{M}", "");
        // [^a-z0-9]: borramos todo lo que NO sea letra o número
        return sinTildes.toLowerCase().replaceAll("[^a-z0-9]", "");
    }

    // MÉTODO DEL PALÍNDROMO
    // Usamos dos índices que avanzan desde los extremos hacia el centro
    static boolean esPalindromo(String frase) {
        String s = normalizar(frase);
        int i = 0;
        int j = s.length() - 1;
        while (i < j) {
            if (s.charAt(i) != s.charAt(j)) {
                return false; // A la primera diferencia ya sabemos que no lo es
            }
            i++;
            j--;
        }
        return true; // Si es una cadena vacía o de una letra, también es palíndromo
    }

    // MÉTODO PARA INVERTIR PALABRAS
    // Invertimos cada palabra manteniendo el orden: "hola mundo" → "aloh odnum"
    static String invertirPalabras(String frase) {
        String[] palabras = frase.trim().split("\\s+"); // \\s+: uno o más espacios seguidos
        StringBuilder sb = new StringBuilder();
        for (int k = 0; k < palabras.length; k++) {
            if (k > 0) {
                sb.append(' ');
            }
            sb.append(new StringBuilder(palabras[k]).reverse()); // reverse() de StringBuilder le da la vuelta
        }
        return sb.toString();
    }

    // MÉTODO DEL PALÍNDROMO MÁS LARGO
    // "Expandimos desde el centro" probando cada posición. Aquí los espacios y las tildes sí cuentan
    static String palindromoMasLargo(String texto) {
        // Recorremos el propio texto: toLowerCase() puede cambiar la longitud ("İ" pasa a 2 caracteres)
        // y los índices ya no servirían para el substring del final
        String s = texto;
        int mejorIni = 0;
        int mejorLong = 0;
        for (int centro = 0; centro < s.length(); centro++) {
            // Dos casos: centro en una letra (impar, "ana") o entre dos letras (par, "otto")
            for (int par = 0; par <= 1; par++) {
                int izq = centro;
                int der = centro + par;
                while (izq >= 0 && der < s.length() && Character.toLowerCase(s.charAt(izq)) == Character.toLowerCase(s.charAt(der))) {
                    izq--; // Mientras coincidan los extremos, nos abrimos hacia fuera
                    der++;
                }
                int longitud = der - izq - 1; // Restamos porque nos hemos pasado una posición por cada lado
                if (longitud > mejorLong) {
                    mejorLong = longitud;
                    mejorIni = izq + 1;
                }
            }
        }
        return texto.substring(mejorIni, mejorIni + mejorLong);
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Declaramos las frases de prueba
        String[] frases = {
            "Dábale arroz a la zorra el abad",
            "Anita lava la tina",
            "¿Acaso hubo búhos acá?",
            "Esto no es un palíndromo",
            "12321",
        };

        // Comprobamos cada frase
        System.out.println("--- ¿Es palíndromo? ---");
        for (String f : frases) {
            System.out.printf("%-35s -> %b%n", f, esPalindromo(f));
        }

        // Invertimos las palabras de una frase
        System.out.println("\n--- Invertir palabras ---");
        System.out.println(invertirPalabras("  Hola   mundo desde Java "));

        // Buscamos el palíndromo más largo
        System.out.println("\n--- Palíndromo más largo ---");
        System.out.println(palindromoMasLargo("el reconocer de otto es radar")); // " reconocer "
        System.out.println(palindromoMasLargo("abcddcbz"));                      // "bcddcb"
    }
}
