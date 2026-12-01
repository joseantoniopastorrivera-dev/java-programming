//Autor: JAPR
//Fecha: 29/Nov/2026
//Realiza un programa que cifre y descifre un texto con el cifrado César sobre el alfabeto español (con Ñ),
//conservando mayúsculas, minúsculas y los caracteres que no son letras. Después, "rompe" un mensaje sin
//conocer el desplazamiento probando los 27 posibles y quedándote con el que tenga más letras frecuentes
//del español (E, A, O, S, N…).

//Nombre de la clase
public class CifradoCesar {

    // Constantes con el alfabeto (27 letras) y las letras más habituales en español
    static final String ALFABETO = "ABCDEFGHIJKLMNÑOPQRSTUVWXYZ";
    static final String FRECUENTES = "EAOSNRILDTU";

    // MÉTODO PARA CIFRAR
    // Desplazamos cada letra "clave" posiciones dentro del alfabeto, dando la vuelta al final
    static String cifrar(String texto, int clave) {
        int n = ALFABETO.length();
        StringBuilder sb = new StringBuilder();
        // Recorremos el texto letra a letra
        for (char c : texto.toCharArray()) {
            boolean minuscula = Character.isLowerCase(c);
            int pos = ALFABETO.indexOf(Character.toUpperCase(c));
            if (pos == -1) {
                sb.append(c); // Dejamos igual los espacios, signos, números y letras con tilde
                continue;
            }
            // Usamos floorMod porque con clave negativa (al descifrar) también da un índice entre 0 y n-1
            char nueva = ALFABETO.charAt(Math.floorMod(pos + clave, n));
            sb.append(minuscula ? Character.toLowerCase(nueva) : nueva); // Respetamos las mayúsculas
        }
        return sb.toString();
    }

    // MÉTODO PARA DESCIFRAR: es cifrar con la clave contraria
    static String descifrar(String texto, int clave) {
        return cifrar(texto, -clave);
    }

    // Método que puntúa un texto: cuántas de sus letras están entre las frecuentes del español
    static int puntuacion(String texto) {
        int p = 0;
        for (char c : texto.toUpperCase().toCharArray()) {
            if (FRECUENTES.indexOf(c) >= 0) {
                p++;
            }
        }
        return p;
    }

    // MÉTODO PARA ADIVINAR LA CLAVE
    // Fuerza bruta: probamos todas las claves y nos quedamos con la mejor puntuada
    static int adivinarClave(String cifrado) {
        int mejorClave = 0;
        int mejorPuntos = -1;
        for (int clave = 0; clave < ALFABETO.length(); clave++) {
            int puntos = puntuacion(descifrar(cifrado, clave));
            if (puntos > mejorPuntos) {
                mejorPuntos = puntos;
                mejorClave = clave;
            }
        }
        return mejorClave;
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Declaramos variables
        String mensaje = "Mañana repasamos colecciones, excepciones y ficheros en Java.";
        int clave = 5;

        // Ciframos, desciframos y mostramos el resultado por pantalla
        String cifrado = cifrar(mensaje, clave);
        System.out.println("Original:   " + mensaje);
        System.out.println("Cifrado:    " + cifrado);
        System.out.println("Descifrado: " + descifrar(cifrado, clave));
        System.out.println("¿Ida y vuelta correcta? " + descifrar(cifrado, clave).equals(mensaje));

        // La Z con clave 1 da la vuelta y pasa a A; la N pasa a Ñ
        System.out.println("\n\"Zona\" con clave 1: " + cifrar("Zona", 1));
        // Clave 27 es lo mismo que clave 0, porque el alfabeto tiene 27 letras
        System.out.println("¿Clave 27 deja el texto igual? " + cifrar(mensaje, 27).equals(mensaje));

        // Rompemos el cifrado sin conocer la clave
        System.out.println("\n--- Romper el cifrado sin la clave ---");
        int adivinada = adivinarClave(cifrado);
        System.out.println("Clave adivinada: " + adivinada);
        System.out.println("Mensaje: " + descifrar(cifrado, adivinada));
    }
}
