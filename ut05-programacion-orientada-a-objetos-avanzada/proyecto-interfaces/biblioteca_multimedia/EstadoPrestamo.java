//Autor: JAPR
//Fecha: 01/Dic/2026
//Clase de ayuda EstadoPrestamo.java

package biblioteca_multimedia;

// Libro y Pelicula guardan un EstadoPrestamo y le delegan el trabajo (composición).
// No se puede poner en Recurso porque las revistas no se prestan
class EstadoPrestamo {
    private boolean prestado = false;

    boolean isPrestado() {
        return prestado;
    }

    void prestar(String titulo) {
        if (prestado) {
            throw new IllegalStateException("\"" + titulo + "\" ya está prestado");
        }
        prestado = true;
    }

    void devolver(String titulo) {
        if (!prestado) {
            throw new IllegalStateException("\"" + titulo + "\" no estaba prestado");
        }
        prestado = false;
    }
}
