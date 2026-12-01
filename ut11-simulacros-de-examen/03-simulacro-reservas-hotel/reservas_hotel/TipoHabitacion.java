//Autor: JAPR
//Fecha: 29/Nov/2026
//Enum TipoHabitacion.java
//Tipos de habitación con su capacidad y su precio por noche.

//Carpeta a la que pertenece
package reservas_hotel;

//Nombre del enum
public enum TipoHabitacion {

    // 1.Valores (capacidad, precio por noche)
    INDIVIDUAL(1, 60),
    DOBLE(2, 90),
    SUITE(4, 180);

    // 2.Atributos
    private final int capacidad;
    private final double precioNoche;

    // 3.Constructor
    TipoHabitacion(int capacidad, double precioNoche) {
        this.capacidad = capacidad;
        this.precioNoche = precioNoche;
    }

    // 4.Getters
    public int getCapacidad() { return capacidad; }
    public double getPrecioNoche() { return precioNoche; }
}
