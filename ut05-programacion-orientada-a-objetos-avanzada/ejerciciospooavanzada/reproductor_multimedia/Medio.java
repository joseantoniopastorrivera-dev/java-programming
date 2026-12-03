//Autor: JAPR
//Fecha: 03/Dic/2026
//Clase Medio.java
//Clase abstracta para cualquier cosa que se pueda reproducir: tiene título y duración.

//Carpeta a la que pertenece
package reproductor_multimedia;

//Nombre de la clase
public abstract class Medio {

    // 1.Atributos
    private final String titulo;
    private final int duracion; // En segundos

    // 2.Constructor
    protected Medio(String titulo, int duracion) {
        if (duracion <= 0) {
            throw new IllegalArgumentException("La duración tiene que ser positiva");
        }
        this.titulo = titulo;
        this.duracion = duracion;
    }

    // 3.Getters
    public String getTitulo() {
        return titulo;
    }

    public int getDuracion() {
        return duracion;
    }

    // 4.Métodos
    public String duracionTexto() {
        return String.format("%d:%02d", duracion / 60, duracion % 60);
    }

    // Cada tipo de medio se reproduce a su manera
    public abstract String reproducir();

    // 5.toString
    @Override
    public String toString() {
        return titulo + " [" + duracionTexto() + "]";
    }
}
