//Autor: JAPR
//Fecha: 03/Dic/2026
//Escribe un programa que diga si una palabra es un isograma, es decir, si ninguna letra se repite.
//No se distinguen mayúsculas de minúsculas y se ignoran espacios y guiones ("seis-uno" no lo es por la "s").
//Ejemplo: "murciélago" es isograma; "programa" no, porque repite la "r", la "a"...

//Nombre de la clase
public class Isograma {

    // MÉTODO QUE QUITA LA TILDE (igual que en Pangrama: "é" y "e" son la misma letra)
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

    // MÉTODO QUE COMPRUEBA SI ES ISOGRAMA
    static boolean esIsograma(String palabra) {
        // Pasamos todo a minúsculas para que "A" y "a" cuenten como la misma letra
        String texto = palabra.toLowerCase();
        // Quitamos las tildes para que "Pelé" cuente la e dos veces
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < texto.length(); i++) {
            sb.append(sinTilde(texto.charAt(i)));
        }
        texto = sb.toString();
        // Recorremos cada letra y miramos si vuelve a aparecer más adelante
        for (int i = 0; i < texto.length(); i++) {
            char c = texto.charAt(i);
            if (c == ' ' || c == '-') {
                continue; // Saltamos espacios y guiones porque no cuentan como letras
            }
            // indexOf(c, i + 1) busca la letra a partir de la posición siguiente
            if (texto.indexOf(c, i + 1) != -1) {
                return false; // Ya sabemos que se repite, no hace falta seguir
            }
        }
        return true;
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Declaramos las palabras de prueba y lo que debería salir
        String[] palabras = {"murciélago", "programa", "Centrifugado", "seis-uno", "Ana", "Pelé"};
        boolean[] esperado = {true, false, true, false, false, false};
        int fallos = 0;

        // Comprobamos cada palabra
        System.out.println("---ISOGRAMAS---");
        for (int i = 0; i < palabras.length; i++) {
            boolean resultado = esIsograma(palabras[i]);
            System.out.println(palabras[i] + " -> " + (resultado ? "es isograma" : "no es isograma"));
            if (resultado != esperado[i]) {
                fallos++;
            }
        }

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
