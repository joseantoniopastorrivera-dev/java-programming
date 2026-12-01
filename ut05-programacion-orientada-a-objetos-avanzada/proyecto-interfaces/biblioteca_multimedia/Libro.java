//Autor: JAPR
//Fecha: 01/Dic/2026
//Clase Libro.java
//Libro de la biblioteca: es un Recurso, se puede prestar y se presta 21 días.

//Carpeta a la que pertenece
package biblioteca_multimedia;

//Nombre de la clase
public class Libro extends Recurso implements Prestable {

    // 1.Atributos
    private final String autor;
    private final int paginas;
    private final EstadoPrestamo estado = new EstadoPrestamo();

    // 2.Constructor
    public Libro(String codigo, String titulo, int anio, String autor, int paginas) {
        super(codigo, titulo, anio);
        this.autor = autor;
        this.paginas = paginas;
    }

    // 3.Métodos
    // Escribimos la ficha del libro
    @Override
    public String ficha() {
        return "Libro de " + autor + ", " + paginas + " págs." + (estado.isPrestado() ? " PRESTADO" : "");
    }

    // Los libros se prestan 21 días
    @Override
    public int diasPrestamo() {
        return 21;
    }

    // Los tres métodos siguientes solo delegan en el objeto EstadoPrestamo
    @Override
    public boolean isPrestado() {
        return estado.isPrestado();
    }

    @Override
    public void prestar() {
        estado.prestar(getTitulo());
    }

    @Override
    public void devolver() {
        estado.devolver(getTitulo());
    }
}
