//Autor: JAPR
//Fecha: 01/Dic/2026
//Clase apoyo EstadoPrestamo.java
//Guarda si un recurso está prestado y controla que no se preste ni se devuelva dos veces.

//Carpeta a la que pertenece
package biblioteca_multimedia;

//Nombre de la clase
// Libro y Pelicula guardan un EstadoPrestamo y le delegan el trabajo (composición).
// No lo podemos poner en Recurso porque las revistas no se prestan
class EstadoPrestamo {

    // 1.Atributos
    private boolean prestado = false;

    // 2.Getters
    boolean isPrestado() {
        return prestado;
    }

    // 3.Métodos
    // Prestamos, si no estaba ya prestado
    void prestar(String titulo) {
        if (prestado) {
            throw new IllegalStateException("\"" + titulo + "\" ya está prestado");
        }
        prestado = true;
    }

    // Devolvemos, si estaba prestado
    void devolver(String titulo) {
        if (!prestado) {
            throw new IllegalStateException("\"" + titulo + "\" no estaba prestado");
        }
        prestado = false;
    }
}
