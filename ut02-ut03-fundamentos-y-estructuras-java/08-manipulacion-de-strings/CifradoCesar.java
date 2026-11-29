//Autor: JAPR
//Fecha: 29/Nov/2026
//CifradoCesar.java (ampliación de manipulación de Strings)
//Enunciado: cifrar y descifrar un texto con el cifrado César sobre el alfabeto español (con Ñ),
//conservando mayúsculas, minúsculas y los caracteres que no son letras. Después, "romper" un
//mensaje sin conocer el desplazamiento probando los 27 posibles y quedándose con el que
//tenga más letras frecuentes del español (E, A, O, S, N…).
//Ejecutar: javac CifradoCesar.java && java CifradoCesar

public class CifradoCesar {
    static final String ALFABETO = "ABCDEFGHIJKLMNÑOPQRSTUVWXYZ"; // 27 letras
    static final String FRECUENTES = "EAOSNRILDTU"; // Las más habituales en español

    // Desplaza cada letra "clave" posiciones dentro del alfabeto, dando la vuelta al final
    static String cifrar(String texto, int clave) {
        int n = ALFABETO.length();
        StringBuilder sb = new StringBuilder();
        for (char c : texto.toCharArray()) {
            boolean minuscula = Character.isLowerCase(c);
            int pos = ALFABETO.indexOf(Character.toUpperCase(c));
            if (pos == -1) {
                sb.append(c); // Espacios, signos, números y letras con tilde se dejan igual
                continue;
            }
            // floorMod: con clave negativa (descifrar) también da un índice entre 0 y n-1
            char nueva = ALFABETO.charAt(Math.floorMod(pos + clave, n));
            sb.append(minuscula ? Character.toLowerCase(nueva) : nueva); // Respeta mayúsculas
        }
        return sb.toString();
    }

    // Descifrar es cifrar con la clave contraria
    static String descifrar(String texto, int clave) {
        return cifrar(texto, -clave);
    }

    // Puntúa un texto: cuántas de sus letras están entre las frecuentes del español
    static int puntuacion(String texto) {
        int p = 0;
        for (char c : texto.toUpperCase().toCharArray()) {
            if (FRECUENTES.indexOf(c) >= 0) {
                p++;
            }
        }
        return p;
    }

    // Ataque por fuerza bruta: prueba todas las claves y se queda con la mejor puntuada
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

    public static void main(String[] args) {
        String mensaje = "Mañana repasamos colecciones, excepciones y ficheros en Java.";
        int clave = 5;

        String cifrado = cifrar(mensaje, clave);
        System.out.println("Original:   " + mensaje);
        System.out.println("Cifrado:    " + cifrado);
        System.out.println("Descifrado: " + descifrar(cifrado, clave));
        System.out.println("¿Ida y vuelta correcta? " + descifrar(cifrado, clave).equals(mensaje));

        // La Z con clave 1 da la vuelta y pasa a A; la N pasa a Ñ
        System.out.println("\n\"Zona\" con clave 1: " + cifrar("Zona", 1));
        // Clave 27 = clave 0: el alfabeto tiene 27 letras
        System.out.println("¿Clave 27 deja el texto igual? " + cifrar(mensaje, 27).equals(mensaje));

        System.out.println("\n--- Romper el cifrado sin la clave ---");
        int adivinada = adivinarClave(cifrado);
        System.out.println("Clave adivinada: " + adivinada);
        System.out.println("Mensaje: " + descifrar(cifrado, adivinada));
    }
}
