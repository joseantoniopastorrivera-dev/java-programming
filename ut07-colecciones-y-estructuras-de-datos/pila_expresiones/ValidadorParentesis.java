//Autor: JAPR
//Fecha: 29/Nov/2026
//Clase ValidadorParentesis.java con una pila

package pila_expresiones;

import java.util.ArrayDeque;
import java.util.Deque;

public final class ValidadorParentesis {
    private static final String ABREN = "([{";
    private static final String CIERRAN = ")]}"; // Misma posición que su pareja en ABREN

    private ValidadorParentesis() { }

    // Devuelve la posición del primer error, la longitud si falta cerrar alguno, o -1 si está bien
    public static int posicionError(String texto) {
        Deque<Integer> pila = new ArrayDeque<>(); // Se guardan posiciones, no caracteres, para saber dónde se abrió
        for (int i = 0; i < texto.length(); i++) {
            char c = texto.charAt(i);
            if (ABREN.indexOf(c) >= 0) {   // indexOf devuelve -1 si no está
                pila.push(i);               // push: mete arriba
            } else if (CIERRAN.indexOf(c) >= 0) {
                if (pila.isEmpty()) {
                    return i;               // Cierra algo que nunca se abrió
                }
                char abierto = texto.charAt(pila.pop()); // pop: saca el de arriba (el último abierto)
                if (ABREN.indexOf(abierto) != CIERRAN.indexOf(c)) {
                    return i;               // Cierra con otro tipo: "(]"
                }
            }
            // Cualquier otro carácter se ignora
        }
        return pila.isEmpty() ? -1 : texto.length(); // Si sobra alguno abierto, el error está al final
    }

    public static boolean equilibrado(String texto) {
        return posicionError(texto) == -1;
    }
}
