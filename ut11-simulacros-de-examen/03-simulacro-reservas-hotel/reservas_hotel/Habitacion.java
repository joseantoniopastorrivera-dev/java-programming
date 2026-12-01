//Autor: JAPR
//Fecha: 29/Nov/2026
//Clase Habitacion.java
//Habitación del hotel con su número y su tipo.

//Carpeta a la que pertenece
package reservas_hotel;

//Nombre de la clase
public class Habitacion {

    // 1.Atributos
    private final int numero;
    private final TipoHabitacion tipo;

    // 2.Constructor
    public Habitacion(int numero, TipoHabitacion tipo) {
        // Comprobamos el número
        if (numero <= 0) {
            throw new IllegalArgumentException("Número de habitación no válido: " + numero);
        }
        this.numero = numero;
        this.tipo = tipo;
    }

    // 3.Getters
    public int getNumero() { return numero; }
    public TipoHabitacion getTipo() { return tipo; }

    // 4.toString
    @Override
    public String toString() {
        return numero + " (" + tipo + ")";
    }
}
