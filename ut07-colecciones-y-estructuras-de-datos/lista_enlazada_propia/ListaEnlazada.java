//Autor: JAPR
//Fecha: 29/Nov/2026
//Clase ListaEnlazada.java
//Lista enlazada genérica hecha a mano: añadir al principio y al final, get, eliminar, contiene, invertir e iterador.

//Carpeta a la que pertenece
package lista_enlazada_propia;

//Importamos las clases que necesitamos
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;

//Nombre de la clase
// Iterable<T>: obliga a tener iterator() y permite usar for (T x : lista)
public class ListaEnlazada<T> implements Iterable<T> {

    // 1.Atributos
    private Nodo<T> cabeza = null; // Primer nodo
    private Nodo<T> cola = null;   // Último nodo: así añadir al final no obliga a recorrer la lista
    private int tamanio = 0;

    // 2.Métodos
    // MÉTODO PARA AÑADIR AL FINAL
    public void anadirAlFinal(T dato) {
        Nodo<T> nuevo = new Nodo<>(dato);
        if (cabeza == null) {     // Lista vacía: el nuevo es primero y último
            cabeza = nuevo;
            cola = nuevo;
        } else {
            cola.siguiente = nuevo; // El último apunta al nuevo
            cola = nuevo;           // Y el nuevo pasa a ser el último
        }
        tamanio++;
    }

    // MÉTODO PARA AÑADIR AL PRINCIPIO
    public void anadirAlPrincipio(T dato) {
        Nodo<T> nuevo = new Nodo<>(dato);
        nuevo.siguiente = cabeza; // El nuevo apunta al que era el primero
        cabeza = nuevo;
        if (cola == null) {       // Si estaba vacía, también es el último
            cola = nuevo;
        }
        tamanio++;
    }

    // Método privado que comprueba que el índice existe
    private void comprobarIndice(int i) {
        if (i < 0 || i >= tamanio) {
            throw new IndexOutOfBoundsException("Índice " + i + " fuera de rango (tamaño " + tamanio + ")");
        }
    }

    // Recorremos desde la cabeza: cuesta O(n), al contrario que en un ArrayList, que es O(1)
    private Nodo<T> nodoEn(int i) {
        comprobarIndice(i);
        Nodo<T> actual = cabeza;
        for (int k = 0; k < i; k++) {
            actual = actual.siguiente;
        }
        return actual;
    }

    // Devolvemos el dato de una posición
    public T get(int i) {
        return nodoEn(i).dato;
    }

    // MÉTODO PARA ELIMINAR
    public T eliminar(int i) {
        comprobarIndice(i);
        T dato;
        if (i == 0) {
            dato = cabeza.dato;
            cabeza = cabeza.siguiente; // El segundo pasa a ser el primero; el antiguo lo recoge el recolector de basura
            if (cabeza == null) {
                cola = null;           // Se ha quedado vacía
            }
        } else {
            Nodo<T> anterior = nodoEn(i - 1);
            dato = anterior.siguiente.dato;
            anterior.siguiente = anterior.siguiente.siguiente; // Nos "saltamos" el nodo borrado
            if (anterior.siguiente == null) {
                cola = anterior;       // Hemos borrado el último
            }
        }
        tamanio--;
        return dato;
    }

    // Comprobamos si contiene un dato
    public boolean contiene(T dato) {
        for (T x : this) { // Usamos nuestro propio iterador
            if (Objects.equals(x, dato)) { // Objects.equals no falla si alguno es null
                return true;
            }
        }
        return false;
    }

    // MÉTODO PARA INVERTIR
    // Damos la vuelta a los enlaces: a → b → c pasa a ser c → b → a
    public void invertir() {
        Nodo<T> anterior = null;
        Nodo<T> actual = cabeza;
        cola = cabeza; // El primero acabará siendo el último
        while (actual != null) {
            Nodo<T> siguiente = actual.siguiente; // Lo guardamos antes de perder la referencia
            actual.siguiente = anterior;          // Invertimos la flecha
            anterior = actual;
            actual = siguiente;
        }
        cabeza = anterior; // El último visitado es la nueva cabeza
    }

    // Devolvemos el tamaño
    public int tamanio() {
        return tamanio;
    }

    // 3.Iterador
    @Override
    public Iterator<T> iterator() {
        return new Iterador(); // Clase interna: puede usar los atributos privados de la lista
    }

    // Clase interna (no static): cada iterador va unido a su lista
    private class Iterador implements Iterator<T> {
        private Nodo<T> actual = cabeza; // Empezamos en el primero

        // ¿Quedan nodos?
        @Override
        public boolean hasNext() {
            return actual != null;
        }

        // Devolvemos el dato actual y avanzamos
        @Override
        public T next() {
            if (actual == null) { // El contrato de Iterator pide esta excepción
                throw new NoSuchElementException();
            }
            T dato = actual.dato;
            actual = actual.siguiente;
            return dato;
        }
    }

    // 4.toString
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        for (Nodo<T> n = cabeza; n != null; n = n.siguiente) { // for con nodos: inicio; condición; avance
            sb.append(n.dato);
            if (n.siguiente != null) {
                sb.append(", ");
            }
        }
        return sb.append("]").toString();
    }
}
