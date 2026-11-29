//Autor: JAPR
//Fecha: 29/Nov/2026
//Programa PruebaHotel.java

package reservas_hotel;

import java.time.LocalDate;

public class PruebaHotel {

    private static void intentar(Hotel h, int hab, String cliente, LocalDate e, LocalDate s, int pers) {
        try {
            System.out.println("OK    " + h.reservar(hab, cliente, e, s, pers));
        } catch (ReservaException ex) {
            System.out.println("NO    hab. " + hab + " para " + cliente + ": " + ex.getMessage());
        }
    }

    public static void main(String[] args) {
        Hotel hotel = new Hotel("Hotel DAM");
        hotel.anadirHabitacion(new Habitacion(101, TipoHabitacion.INDIVIDUAL));
        hotel.anadirHabitacion(new Habitacion(102, TipoHabitacion.DOBLE));
        hotel.anadirHabitacion(new Habitacion(103, TipoHabitacion.DOBLE));
        hotel.anadirHabitacion(new Habitacion(201, TipoHabitacion.SUITE));

        LocalDate d = LocalDate.of(2027, 7, 1); // Fechas inventadas de julio de 2027
        System.out.println("--- Reservas ---");
        intentar(hotel, 102, "Ana", d, d.plusDays(3), 2);              // 1-4 de julio
        intentar(hotel, 102, "Luis", d.plusDays(3), d.plusDays(5), 2);  // Entra el día que Ana sale: vale
        intentar(hotel, 102, "Marta", d.plusDays(2), d.plusDays(4), 1); // Se solapa con las dos
        intentar(hotel, 201, "JAPR", d, d.plusDays(8), 4);              // 8 noches: -15 %
        intentar(hotel, 101, "Pedro", d, d.plusDays(1), 2);             // Individual para 2
        intentar(hotel, 103, "Eva", d.plusDays(5), d.plusDays(5), 1);   // Salida = entrada
        intentar(hotel, 999, "Nadie", d, d.plusDays(1), 1);             // No existe

        System.out.println("\n--- Disponibles para 2 personas del 2 al 4 de julio ---");
        System.out.println(hotel.disponibles(d.plusDays(1), d.plusDays(3), 2)); // 103 y nada más (201 ocupada)

        System.out.println("\n--- Ocupación ---");
        for (int i = 0; i <= 5; i++) {
            LocalDate dia = d.plusDays(i);
            System.out.printf("Noche del %s: %5.1f %%%n", dia, hotel.ocupacion(dia));
        }

        System.out.println("\n--- Facturación por tipo (EnumMap) ---");
        System.out.println(hotel.facturacionPorTipo());

        System.out.println("\n--- Cancelación ---");
        String codigo = hotel.getReservas().get(0).getCodigo();
        System.out.println("¿Cancelada " + codigo + "? " + hotel.cancelar(codigo));
        System.out.println("¿Cancelada R9999? " + hotel.cancelar("R9999"));
        intentar(hotel, 102, "Marta", d.plusDays(1), d.plusDays(3), 1); // Ahora sí cabe
        System.out.println("Reservas activas: " + hotel.getReservas().size());
    }
}
