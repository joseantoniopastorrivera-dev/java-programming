//Autor: JAPR
//Fecha: 30/Nov/2026
//Anagramas.java (ampliación de manipulación de Strings)
//Enunciado: decidir si dos frases son anagramas (mismas letras con la misma frecuencia,
//ignorando espacios, signos, mayúsculas y tildes) de dos formas: ordenando las letras y
//contando apariciones en un array. Después, agrupar una lista de palabras por anagramas.
//Ejecutar: javac Anagramas.java && java Anagramas

import java.text.Normalizer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public class Anagramas {

    // Solo letras a-z y ñ, en minúsculas y sin tildes
    static String limpiar(String s) {
        // Se protege la ñ antes de quitar tildes: NFD la descompondría en n + virgulilla
        String sinTildes = Normalizer.normalize(s.toLowerCase().replace('ñ', '\u0001'), Normalizer.Form.NFD)
                .replaceAll("\\p{M}", "")
                .replace('\u0001', 'ñ');
        return sinTildes.replaceAll("[^a-zñ]", "");
    }

    // Forma 1: ordenar las letras. Dos anagramas ordenados son la misma cadena. Coste O(n log n)
    static String firma(String s) {
        char[] letras = limpiar(s).toCharArray();
        Arrays.sort(letras);
        return new String(letras);
    }

    static boolean anagramaOrdenando(String a, String b) {
        return firma(a).equals(firma(b));
    }

    // Forma 2: contar. Se suma con una frase y se resta con la otra; todo debe quedar a 0. Coste O(n)
    static boolean anagramaContando(String a, String b) {
        int[] cuenta = new int[27]; // 26 letras + ñ en la posición 26
        for (char c : limpiar(a).toCharArray()) {
            cuenta[c == 'ñ' ? 26 : c - 'a']++;
        }
        for (char c : limpiar(b).toCharArray()) {
            cuenta[c == 'ñ' ? 26 : c - 'a']--;
        }
        for (int n : cuenta) {
            if (n != 0) return false;
        }
        return true;
    }

    public static void main(String[] args) {
        String[][] pares = {
            {"Roma", "amor"},
            {"La mano", "lo mana"},
            {"Ámbar", "Braman"},          // Distinto número de letras
            {"Saco", "cosa"},
            {"Caña", "acá ñ"},            // La ñ cuenta como letra propia
            {"Año", "ano"},               // Ñ y N son letras distintas
        };
        for (String[] p : pares) {
            System.out.printf("%-10s / %-10s -> ordenando: %-5b contando: %b%n",
                    p[0], p[1], anagramaOrdenando(p[0], p[1]), anagramaContando(p[0], p[1]));
        }

        // Agrupar: palabras con la misma firma van al mismo grupo
        String[] palabras = {"rata", "tara", "arta", "saco", "cosa", "caso", "ocas", "mar", "ram", "luz"};
        Map<String, List<String>> grupos = new TreeMap<>();
        for (String w : palabras) {
            grupos.computeIfAbsent(firma(w), k -> new ArrayList<>()).add(w);
        }
        System.out.println("\nGrupos de anagramas:");
        for (List<String> g : grupos.values()) {
            System.out.println("  " + g);
        }
    }
}
