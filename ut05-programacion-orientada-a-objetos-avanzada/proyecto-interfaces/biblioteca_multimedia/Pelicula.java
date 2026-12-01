//Autor: JAPR
//Fecha: 01/Dic/2026
//Clase Pelicula.java

package biblioteca_multimedia;

public class Pelicula extends Recurso implements Prestable {
    private static final int ANIO_ACTUAL = 2026; // Fijo para que el ejemplo dé siempre lo mismo

    private final String director;
    private final int minutos;
    private final EstadoPrestamo estado = new EstadoPrestamo();

    public Pelicula(String codigo, String titulo, int anio, String director, int minutos) {
        super(codigo, titulo, anio);
        this.director = director;
        this.minutos = minutos;
    }

    @Override
    public String ficha() {
        return "Película de " + director + ", " + minutos + " min" + (estado.isPrestado() ? " PRESTADO" : "");
    }

    // Las novedades (dos últimos años) se prestan menos días para que circulen más
    @Override
    public int diasPrestamo() {
        return antiguedad(ANIO_ACTUAL) <= 1 ? 3 : 7;
    }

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
