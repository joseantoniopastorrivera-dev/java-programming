//Autor: JAPR
//Fecha: 01/Dic/2026
//Clase Pelicula.java
//Película de la biblioteca: se puede prestar, y las novedades se prestan menos días.

//Carpeta a la que pertenece
package biblioteca_multimedia;

//Nombre de la clase
public class Pelicula extends Recurso implements Prestable {

    // 1.Atributos
    private static final int ANIO_ACTUAL = 2026; // Lo dejamos fijo para que el ejemplo dé siempre lo mismo

    private final String director;
    private final int minutos;
    private final EstadoPrestamo estado = new EstadoPrestamo();

    // 2.Constructor
    public Pelicula(String codigo, String titulo, int anio, String director, int minutos) {
        super(codigo, titulo, anio);
        this.director = director;
        this.minutos = minutos;
    }

    // 3.Métodos
    // Escribimos la ficha de la película
    @Override
    public String ficha() {
        return "Película de " + director + ", " + minutos + " min" + (estado.isPrestado() ? " PRESTADO" : "");
    }

    // Las novedades (dos últimos años) se prestan menos días para que circulen más
    @Override
    public int diasPrestamo() {
        return antiguedad(ANIO_ACTUAL) <= 1 ? 3 : 7;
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
