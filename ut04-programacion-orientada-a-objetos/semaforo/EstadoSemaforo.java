//Autor: JAPR
//Fecha: 30/Nov/2026
//Enumerado EstadoSemaforo.java

package semaforo;

public enum EstadoSemaforo {
    VERDE(30),
    AMBAR(5),
    ROJO(35),
    INTERMITENTE(0); // Duración 0: no avanza solo

    private final int duracion; // Segundos que dura el estado

    EstadoSemaforo(int duracion) {
        this.duracion = duracion;
    }

    public int getDuracion() {
        return duracion;
    }

    // La transición la decide el propio estado: el semáforo no necesita un if por cada caso
    public EstadoSemaforo siguiente() {
        switch (this) { // switch sobre la constante actual
            case VERDE: return AMBAR;
            case AMBAR: return ROJO;
            case ROJO:  return VERDE;
            default:    return INTERMITENTE; // Intermitente se queda igual hasta que lo reparen
        }
    }
}
