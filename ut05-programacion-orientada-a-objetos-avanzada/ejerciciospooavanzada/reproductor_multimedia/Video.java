//Autor: JAPR
//Fecha: 03/Dic/2026
//Clase Video.java
//Vídeo con resolución; los 4K gastan el doble de datos.

//Carpeta a la que pertenece
package reproductor_multimedia;

//Nombre de la clase
public class Video extends Medio {

    // 1.Atributos
    private final String resolucion;

    // 2.Constructor
    public Video(String titulo, String resolucion, int duracion) {
        super(titulo, duracion);
        this.resolucion = resolucion;
    }

    // 4.Métodos
    // MÉTODO DE LOS DATOS: 1 MB por segundo, el doble en 4K
    public int megasConsumidos() {
        return "4K".equals(resolucion) ? getDuracion() * 2 : getDuracion(); // "4K".equals evita un error si resolucion es null
    }

    @Override
    public String reproducir() {
        return "▶ Vídeo " + getTitulo() + " en " + resolucion + " (" + megasConsumidos() + " MB)";
    }
}
