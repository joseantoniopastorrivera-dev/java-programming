//Autor: JAPR
//Fecha: 03/Dic/2026
//Escribe un programa que, dada una frase, muestre:
//  a) la frase con las palabras en orden inverso ("hola que tal" -> "tal que hola");
//  b) cada palabra escrita al revés pero en su sitio ("hola que tal" -> "aloh euq lat");
//  c) la palabra más larga (si hay empate, la primera).
//Hazlo sin usar StringBuilder.reverse(), recorriendo los caracteres con un bucle.

//Nombre de la clase
public class InvertirPalabras {

    // MÉTODO QUE DA LA VUELTA A UNA PALABRA
    static String alReves(String palabra) {
        String resultado = "";
        // Recorremos desde el último carácter hasta el primero
        for (int i = palabra.length() - 1; i >= 0; i--) {
            resultado += palabra.charAt(i);
        }
        return resultado;
    }

    // MÉTODO QUE INVIERTE EL ORDEN DE LAS PALABRAS
    static String ordenInverso(String frase) {
        String[] palabras = frase.trim().split("\\s+"); // \\s+ = uno o más espacios
        String resultado = "";
        for (int i = palabras.length - 1; i >= 0; i--) {
            resultado += palabras[i];
            if (i > 0) {
                resultado += " ";
            }
        }
        return resultado;
    }

    // MÉTODO QUE INVIERTE CADA PALABRA EN SU SITIO
    static String cadaPalabraAlReves(String frase) {
        String[] palabras = frase.trim().split("\\s+");
        String resultado = "";
        for (int i = 0; i < palabras.length; i++) {
            resultado += alReves(palabras[i]);
            if (i < palabras.length - 1) {
                resultado += " ";
            }
        }
        return resultado;
    }

    // MÉTODO QUE BUSCA LA PALABRA MÁS LARGA
    static String masLarga(String frase) {
        String mejor = "";
        for (String p : frase.trim().split("\\s+")) {
            if (p.length() > mejor.length()) { // Con > (y no >=) nos quedamos con la primera en caso de empate
                mejor = p;
            }
        }
        return mejor;
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Declaramos la frase de prueba
        String frase = "  hola   que tal estamos hoy  ";

        // Mostramos el resultado por pantalla
        System.out.println("---INVERTIR PALABRAS---");
        System.out.println("Orden inverso:      " + ordenInverso(frase));
        System.out.println("Cada una al revés:  " + cadaPalabraAlReves(frase));
        System.out.println("La más larga:       " + masLarga(frase));

        // Veredicto final
        boolean ok = ordenInverso(frase).equals("hoy estamos tal que hola")
                && cadaPalabraAlReves(frase).equals("aloh euq lat somatse yoh")
                && masLarga(frase).equals("estamos");
        System.out.println(ok ? "Todas las pruebas correctas" : "Hay fallos");
    }
}
