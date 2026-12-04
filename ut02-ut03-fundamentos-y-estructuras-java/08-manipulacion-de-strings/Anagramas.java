//Autor: JAPR
//Fecha: 30/Nov/2026
//Realiza un programa que diga si dos frases son anagramas (mismas letras con la misma frecuencia, ignorando
//espacios, signos, mayúsculas y tildes) de dos formas: ordenando las letras y contando apariciones en un
//array. Después, agrupa una lista de palabras por anagramas.

//Importamos las clases que necesitamos
import java.text.Normalizer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

//Nombre de la clase
public class Anagramas {

    // MÉTODO PARA LIMPIAR EL TEXTO
    // Dejamos solo letras a-z y ñ, en minúsculas y sin tildes
    static String limpiar(String s) {
        // Protegemos la ñ antes de quitar tildes, porque NFD la descompondría en n + virgulilla
        String sinTildes = Normalizer.normalize(s.toLowerCase().replace('ñ', '\u0001'), Normalizer.Form.NFD)
                .replaceAll("\\p{M}", "")
                .replace('\u0001', 'ñ');
        return sinTildes.replaceAll("[^a-zñ]", "");
    }

    // FORMA 1: ORDENANDO LAS LETRAS
    // Dos anagramas ordenados son la misma cadena. Coste O(n log n)
    static String firma(String s) {
        char[] letras = limpiar(s).toCharArray();
        Arrays.sort(letras);
        return new String(letras);
    }

    // Método que compara las dos firmas
    static boolean anagramaOrdenando(String a, String b) {
        return firma(a).equals(firma(b));
    }

    // FORMA 2: CONTANDO
    // Sumamos con una frase y restamos con la otra; todo tiene que quedar a 0. Coste O(n)
    static boolean anagramaContando(String a, String b) {
        int[] cuenta = new int[27]; // 26 letras + la ñ en la posición 26
        // Sumamos las letras de la primera frase
        for (char c : limpiar(a).toCharArray()) {
            cuenta[c == 'ñ' ? 26 : c - 'a']++;
        }
        // Restamos las letras de la segunda
        for (char c : limpiar(b).toCharArray()) {
            cuenta[c == 'ñ' ? 26 : c - 'a']--;
        }
        // Comprobamos que todo ha quedado a 0
        for (int n : cuenta) {
            if (n != 0) return false;
        }
        return true;
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Declaramos las parejas de prueba
        String[][] pares = {
            {"Roma", "amor"},
            {"La mano", "lo mana"},
            {"Ámbar", "Braman"},          // Distinto número de letras
            {"Saco", "cosa"},
            {"Caña", "acá ñ"},            // La ñ cuenta como letra propia
            {"Año", "ano"},               // Ñ y N son letras distintas
        };
        // Resultado esperado de cada pareja, en el mismo orden
        boolean[] esperados = {true, true, false, true, true, false};
        int fallos = 0;

        // Comprobamos cada pareja de las dos formas
        for (int i = 0; i < pares.length; i++) {
            String[] p = pares[i];
            if (anagramaOrdenando(p[0], p[1]) != esperados[i] || anagramaContando(p[0], p[1]) != esperados[i]) fallos++;
            System.out.printf("%-10s / %-10s -> ordenando: %-5b contando: %b%n",
                    p[0], p[1], anagramaOrdenando(p[0], p[1]), anagramaContando(p[0], p[1]));
        }

        // Agrupamos: las palabras con la misma firma van al mismo grupo
        String[] palabras = {"rata", "tara", "arta", "saco", "cosa", "caso", "ocas", "mar", "ram", "luz"};
        Map<String, List<String>> grupos = new TreeMap<>();
        for (String w : palabras) {
            grupos.computeIfAbsent(firma(w), k -> new ArrayList<>()).add(w);
        }

        // Mostramos los grupos por pantalla
        System.out.println("\nGrupos de anagramas:");
        for (List<String> g : grupos.values()) {
            System.out.println("  " + g);
        }
        if (!grupos.values().toString().equals("[[rata, tara, arta], [saco, cosa, caso, ocas], [mar, ram], [luz]]")) fallos++;

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
