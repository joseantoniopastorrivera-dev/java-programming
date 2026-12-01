//Autor: JAPR
//Fecha: 01/Dic/2026
//Clase Libro.java

package biblioteca_multimedia;

public class Libro extends Recurso implements Prestable {
    private final String autor;
    private final int paginas;
    private final EstadoPrestamo estado = new EstadoPrestamo();

    public Libro(String codigo, String titulo, int anio, String autor, int paginas) {
        super(codigo, titulo, anio);
        this.autor = autor;
        this.paginas = paginas;
    }

    @Override
    public String ficha() {
        return "Libro de " + autor + ", " + paginas + " págs." + (estado.isPrestado() ? " PRESTADO" : "");
    }

    @Override
    public int diasPrestamo() {
        return 21;
    }

    // Los tres métodos solo delegan en el objeto EstadoPrestamo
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
