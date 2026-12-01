//Autor: JAPR
//Fecha: 28/Nov/2026
//Clase Libro.java
//Libro de la biblioteca con equals y hashCode por ISBN.

//Carpeta a la que pertenece
package biblioteca_ampliada;

//Nombre de la clase
public class Libro {

    // 1.Atributos
    private final String titulo; // final: un libro no cambia de título ni de ISBN
    private final String autor;
    private final String isbn;
    private boolean prestado;    // Este sí cambia: no es final

    // 2.Constructor
    public Libro(String titulo, String autor, String isbn) {
        this.titulo = titulo;
        this.autor = autor;
        this.isbn = isbn;
        this.prestado = false; // Un libro nuevo está disponible
    }

    // 3.Getters y Setters
    public String getTitulo() { return titulo; }
    public String getAutor() { return autor; }
    public String getIsbn() { return isbn; }
    public boolean isPrestado() { return prestado; } // Con boolean, el getter empieza por "is"

    // Solo debería llamarlo la biblioteca: no lleva public (visibilidad de paquete)
    void setPrestado(boolean prestado) {
        this.prestado = prestado;
    }

    // 4.equals, hashCode y toString
    // Dos libros son el mismo si tienen el mismo ISBN, aunque sean objetos distintos
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;                  // Mismo objeto en memoria
        if (!(o instanceof Libro)) return false;     // null o de otra clase: no son iguales
        Libro otro = (Libro) o;                      // Cast seguro tras el instanceof
        return isbn.equals(otro.isbn);               // Comparamos el contenido, no la referencia
    }

    // Regla de Java: si dos objetos son equals, deben tener el mismo hashCode.
    // Si no lo redefinimos, ArrayList.contains() funciona pero HashSet y HashMap fallarían
    @Override
    public int hashCode() {
        return isbn.hashCode(); // Usamos el mismo campo que en equals
    }

    @Override
    public String toString() {
        // Operador ternario: condición ? valor_si_true : valor_si_false
        return titulo + " (" + autor + ") [" + isbn + "] " + (prestado ? "PRESTADO" : "disponible");
    }
}
