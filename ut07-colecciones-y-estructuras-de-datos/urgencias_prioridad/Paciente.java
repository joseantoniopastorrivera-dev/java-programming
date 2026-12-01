//Autor: JAPR
//Fecha: 01/Dic/2026
//Clase Paciente.java
//Paciente de urgencias con su nivel de triaje (enum) y su número de llegada.

//Carpeta a la que pertenece
package urgencias_prioridad;

//Nombre de la clase
public class Paciente {

    // Niveles de triaje: el orden de declaración es el de gravedad (ROJO el primero)
    public enum Triaje { ROJO, NARANJA, AMARILLO, VERDE, AZUL }

    // 1.Atributos
    private final String nombre;
    private final Triaje triaje;
    private final int llegada; // Número de llegada: desempata a igual gravedad

    // 2.Constructor (sin public: solo lo crea Urgencias, que está en el mismo paquete)
    Paciente(String nombre, Triaje triaje, int llegada) {
        this.nombre = nombre;
        this.triaje = triaje;
        this.llegada = llegada;
    }

    // 3.Getters
    public String getNombre() { return nombre; }
    public Triaje getTriaje() { return triaje; }
    public int getLlegada() { return llegada; }

    // 4.toString
    @Override
    public String toString() {
        return nombre + " (" + triaje + ", llegó " + llegada + "º)";
    }
}
