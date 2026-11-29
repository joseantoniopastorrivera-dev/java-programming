//Autor: JAPR
//Fecha: 29/Nov/2026
//Programa PruebaListaEnlazada.java

package lista_enlazada_propia;

import java.util.Collections;
import java.util.LinkedList;
import java.util.Random;

public class PruebaListaEnlazada {
    public static void main(String[] args) {
        ListaEnlazada<String> lista = new ListaEnlazada<>();
        lista.anadirAlFinal("b");
        lista.anadirAlFinal("c");
        lista.anadirAlPrincipio("a");
        lista.anadirAlFinal("d");
        System.out.println("Lista: " + lista + " (tamaño " + lista.tamanio() + ")");
        System.out.println("get(2): " + lista.get(2));
        System.out.println("¿Contiene c? " + lista.contiene("c") + " | ¿Contiene z? " + lista.contiene("z"));

        System.out.print("Recorrida con for-each:");
        for (String s : lista) { // Posible gracias a Iterable
            System.out.print(" " + s);
        }
        System.out.println();

        System.out.println("Eliminado el índice 1: " + lista.eliminar(1) + " -> " + lista);
        System.out.println("Eliminado el último: " + lista.eliminar(lista.tamanio() - 1) + " -> " + lista);
        lista.anadirAlFinal("e"); // Comprueba que la cola se actualizó bien al borrar el último
        System.out.println("Añadido e al final: " + lista);
        lista.invertir();
        System.out.println("Invertida: " + lista);

        try {
            lista.get(10);
        } catch (IndexOutOfBoundsException e) {
            System.out.println("Error: " + e.getMessage());
        }

        // Comparación con LinkedList: mil operaciones al azar deben dejar las dos listas iguales
        System.out.println("\n--- Comparación con java.util.LinkedList ---");
        Random r = new Random(2026);
        ListaEnlazada<Integer> mia = new ListaEnlazada<>();
        LinkedList<Integer> java = new LinkedList<>();
        for (int i = 0; i < 1000; i++) {
            int op = r.nextInt(4);
            if (op == 0) {
                mia.anadirAlFinal(i);
                java.addLast(i);
            } else if (op == 1) {
                mia.anadirAlPrincipio(i);
                java.addFirst(i);
            } else if (op == 2 && java.size() > 0) {
                int pos = r.nextInt(java.size());
                mia.eliminar(pos);
                java.remove(pos); // remove(int) borra por posición
            } else if (op == 3) {
                mia.invertir();
                Collections.reverse(java);
            }
        }
        // Las dos tienen el mismo formato de toString: [a, b, c]
        System.out.println("Tamaño: " + mia.tamanio() + " / " + java.size());
        System.out.println("¿Iguales? " + mia.toString().equals(java.toString()));
    }
}
