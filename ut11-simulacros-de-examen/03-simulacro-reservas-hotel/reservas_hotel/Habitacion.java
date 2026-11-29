//Autor: JAPR
//Fecha: 29/Nov/2026
//Entidad Habitacion.java

package reservas_hotel;

public class Habitacion {
    private final int numero;
    private final TipoHabitacion tipo;

    public Habitacion(int numero, TipoHabitacion tipo) {
        if (numero <= 0) {
            throw new IllegalArgumentException("Número de habitación no válido: " + numero);
        }
        this.numero = numero;
        this.tipo = tipo;
    }

    public int getNumero() { return numero; }
    public TipoHabitacion getTipo() { return tipo; }

    @Override
    public String toString() {
        return numero + " (" + tipo + ")";
    }
}
