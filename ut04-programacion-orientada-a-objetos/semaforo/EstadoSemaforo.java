//Autor: JAPR
//Fecha: 30/Nov/2026
//Enum EstadoSemaforo.java
//Estados del semáforo con su duración y el estado al que pasa cada uno.

//Carpeta a la que pertenece
package semaforo;

//Nombre del enum
public enum EstadoSemaforo {

    // 1.Valores
    VERDE(30),
    AMBAR(5),
    ROJO(35),
    INTERMITENTE(0); // Duración 0: no avanza solo

    // 2.Atributos
    private final int duracion; // Segundos que dura el estado

    // 3.Constructor
    EstadoSemaforo(int duracion) {
        this.duracion = duracion;
    }

    // 4.Getters
    public int getDuracion() {
        return duracion;
    }

    // 5.Métodos
    // La transición la decide el propio estado: así el semáforo no necesita un if por cada caso
    public EstadoSemaforo siguiente() {
        switch (this) { // Hacemos el switch sobre la constante actual
            case VERDE: return AMBAR;
            case AMBAR: return ROJO;
            case ROJO:  return VERDE;
            default:    return INTERMITENTE; // Intermitente se queda igual hasta que lo reparen
        }
    }
}
