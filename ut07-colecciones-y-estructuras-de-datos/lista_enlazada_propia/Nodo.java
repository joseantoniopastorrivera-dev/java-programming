//Autor: JAPR
//Fecha: 29/Nov/2026
//Clase genérica Nodo.java

package lista_enlazada_propia;

// <T>: tipo genérico. Al usarla se decide qué guarda: Nodo<String>, Nodo<Integer>…
class Nodo<T> { // Sin public: solo la usa la lista, dentro del paquete
    T dato;          // El valor guardado
    Nodo<T> siguiente; // Referencia al siguiente nodo; null en el último

    Nodo(T dato) {
        this.dato = dato;
        this.siguiente = null; // Al crearlo aún no está enlazado con nada
    }
}
