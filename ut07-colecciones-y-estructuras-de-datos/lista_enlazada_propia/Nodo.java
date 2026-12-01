//Autor: JAPR
//Fecha: 29/Nov/2026
//Clase apoyo Nodo.java
//Nodo genérico de la lista enlazada: guarda un dato y la referencia al siguiente nodo.

//Carpeta a la que pertenece
package lista_enlazada_propia;

//Nombre de la clase
// <T>: tipo genérico. Al usarla se decide qué guarda: Nodo<String>, Nodo<Integer>…
class Nodo<T> { // Sin public: solo la usa la lista, dentro del paquete

    // 1.Atributos
    T dato;          // El valor guardado
    Nodo<T> siguiente; // Referencia al siguiente nodo; null en el último

    // 2.Constructor
    Nodo(T dato) {
        this.dato = dato;
        this.siguiente = null; // Al crearlo aún no está enlazado con nada
    }
}
