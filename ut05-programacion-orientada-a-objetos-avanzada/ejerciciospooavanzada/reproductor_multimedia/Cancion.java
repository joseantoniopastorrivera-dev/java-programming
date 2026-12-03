//Autor: JAPR
//Fecha: 03/Dic/2026
//Clase Cancion.java
//Canción de un artista.

//Carpeta a la que pertenece
package reproductor_multimedia;

//Nombre de la clase
public class Cancion extends Medio {

    // 1.Atributos
    private final String artista;

    // 2.Constructor
    public Cancion(String titulo, String artista, int duracion) {
        super(titulo, duracion);
        this.artista = artista;
    }

    // 4.Métodos
    @Override
    public String reproducir() {
        return "♪ Sonando " + getTitulo() + " de " + artista;
    }

    // 5.toString
    @Override
    public String toString() {
        return super.toString() + " - " + artista; // Reutilizamos el toString del padre y añadimos
    }
}
