//Autor: JAPR
//Fecha: 29/Nov/2026
//Enumerado TipoHabitacion.java

package reservas_hotel;

public enum TipoHabitacion {
    INDIVIDUAL(1, 60),
    DOBLE(2, 90),
    SUITE(4, 180);

    private final int capacidad;
    private final double precioNoche;

    TipoHabitacion(int capacidad, double precioNoche) {
        this.capacidad = capacidad;
        this.precioNoche = precioNoche;
    }

    public int getCapacidad() { return capacidad; }
    public double getPrecioNoche() { return precioNoche; }
}
