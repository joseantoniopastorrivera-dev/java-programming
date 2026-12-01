//Autor: JAPR
//Fecha: 01/Dic/2026
//Entidad Paciente.java con el enum Triaje

package urgencias_prioridad;

public class Paciente {

    // Niveles de triaje: el orden de declaración es el de gravedad (ROJO el primero)
    public enum Triaje { ROJO, NARANJA, AMARILLO, VERDE, AZUL }

    private final String nombre;
    private final Triaje triaje;
    private final int llegada; // Número de llegada: desempata a igual gravedad

    Paciente(String nombre, Triaje triaje, int llegada) {
        this.nombre = nombre;
        this.triaje = triaje;
        this.llegada = llegada;
    }

    public String getNombre() { return nombre; }
    public Triaje getTriaje() { return triaje; }
    public int getLlegada() { return llegada; }

    @Override
    public String toString() {
        return nombre + " (" + triaje + ", llegó " + llegada + "º)";
    }
}
