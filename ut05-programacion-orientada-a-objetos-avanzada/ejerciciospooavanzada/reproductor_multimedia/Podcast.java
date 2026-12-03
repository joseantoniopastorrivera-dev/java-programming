//Autor: JAPR
//Fecha: 03/Dic/2026
//Clase Podcast.java
//Episodio de podcast que se salta la introducción al reproducir.

//Carpeta a la que pertenece
package reproductor_multimedia;

//Nombre de la clase
public class Podcast extends Medio {

    // 1.Atributos
    public static final int INTRO = 30;
    private final int episodio;

    // 2.Constructor
    public Podcast(String titulo, int episodio, int duracion) {
        super(titulo, duracion);
        this.episodio = episodio;
    }

    // 4.Métodos
    @Override
    public String reproducir() {
        int inicio = Math.min(INTRO, getDuracion()); // Si dura menos de 30 s, no saltamos más de lo que hay
        return "• Episodio " + episodio + " de " + getTitulo() + " (empieza en el segundo " + inicio + ")";
    }
}
