//Autor: JAPR
//Fecha: 28/Nov/2026
//Excepción LibroNoDisponibleException.java
//Excepción comprobada para cuando el libro no existe o ya está prestado.

//Carpeta a la que pertenece
package biblioteca_ampliada;

//Nombre de la clase
// Comprobada (hereda de Exception): quien preste un libro tiene que tratar el caso
public class LibroNoDisponibleException extends Exception {
    private static final long serialVersionUID = 1L; // Versión de serialización

    // Constructor: solo recibe el mensaje y se lo pasa al constructor de Exception
    public LibroNoDisponibleException(String mensaje) {
        super(mensaje);
    }
}
