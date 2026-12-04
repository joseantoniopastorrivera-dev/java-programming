//Autor: JAPR
//Fecha: 29/Nov/2026
//Clase Hotel.java
//Lógica de reservas del hotel: reservar validando, cancelar, ver disponibles, ocupación y facturación por tipo.

//Carpeta a la que pertenece
package reservas_hotel;

//Importamos las clases que necesitamos
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

//Nombre de la clase
public class Hotel {

    // 1.Atributos
    private final String nombre;
    private final Map<Integer, Habitacion> habitaciones = new TreeMap<>(); // Ordenadas por número
    private final List<Reserva> reservas = new ArrayList<>();

    // 2.Constructor
    public Hotel(String nombre) {
        this.nombre = nombre;
    }

    // 3.Getters
    public String getNombre() { return nombre; }

    // 4.Métodos
    // Añadimos una habitación sin repetir número
    public void anadirHabitacion(Habitacion h) {
        if (habitaciones.putIfAbsent(h.getNumero(), h) != null) {
            throw new IllegalArgumentException("La habitación " + h.getNumero() + " ya existe");
        }
    }

    // ¿Está libre la habitación en esas fechas?
    private boolean libre(Habitacion h, LocalDate entrada, LocalDate salida) {
        for (Reserva r : reservas) {
            if (r.getHabitacion() == h && r.seSolapa(entrada, salida)) { // == vale porque es el mismo objeto del mapa
                return false;
            }
        }
        return true;
    }

    // MÉTODO PARA RESERVAR
    public Reserva reservar(int numero, String cliente, LocalDate entrada, LocalDate salida, int personas)
            throws ReservaException {
        // Comprobamos la habitación, las fechas, las personas y que esté libre
        Habitacion h = habitaciones.get(numero);
        if (h == null) {
            throw new ReservaException("No existe la habitación " + numero);
        }
        if (!salida.isAfter(entrada)) {
            throw new ReservaException("La salida tiene que ser posterior a la entrada");
        }
        if (personas < 1 || personas > h.getTipo().getCapacidad()) {
            throw new ReservaException("La habitación " + numero + " admite de 1 a " + h.getTipo().getCapacidad() + " personas");
        }
        if (!libre(h, entrada, salida)) {
            throw new ReservaException("La habitación " + numero + " está ocupada en esas fechas");
        }
        Reserva r = new Reserva(h, cliente, entrada, salida, personas); // Solo la creamos si todo es válido
        reservas.add(r);
        return r;
    }

    // MÉTODO PARA CANCELAR
    public boolean cancelar(String codigo) {
        Iterator<Reserva> it = reservas.iterator();
        while (it.hasNext()) {
            if (it.next().getCodigo().equals(codigo)) {
                it.remove(); // Borrado seguro durante el recorrido
                return true;
            }
        }
        return false;
    }

    // Devolvemos las habitaciones libres con sitio suficiente
    public List<Habitacion> disponibles(LocalDate entrada, LocalDate salida, int personas) {
        List<Habitacion> lista = new ArrayList<>();
        if (!salida.isAfter(entrada) || personas < 1) {
            return lista; // Mismos datos que rechaza reservar: no hay ninguna habitación que ofrecer
        }
        for (Habitacion h : habitaciones.values()) {
            if (h.getTipo().getCapacidad() >= personas && libre(h, entrada, salida)) {
                lista.add(h);
            }
        }
        return lista;
    }

    // MÉTODO DE LA OCUPACIÓN
    // Porcentaje de habitaciones ocupadas la noche de ese día
    public double ocupacion(LocalDate dia) {
        if (habitaciones.isEmpty()) {
            return 0;
        }
        int ocupadas = 0;
        for (Reserva r : reservas) {
            if (r.ocupaLaNoche(dia)) {
                ocupadas++; // Una habitación no puede tener dos reservas la misma noche: no se cuenta doble
            }
        }
        return 100.0 * ocupadas / habitaciones.size();
    }

    // MÉTODO DE LA FACTURACIÓN POR TIPO
    // EnumMap: un mapa optimizado cuyas claves son las constantes de un enum (y salen en su orden)
    public Map<TipoHabitacion, Double> facturacionPorTipo() {
        Map<TipoHabitacion, Double> total = new EnumMap<>(TipoHabitacion.class);
        for (TipoHabitacion t : TipoHabitacion.values()) {
            total.put(t, 0.0); // Así aparecen también los tipos sin reservas
        }
        for (Reserva r : reservas) {
            total.merge(r.getHabitacion().getTipo(), r.importe(), Double::sum);
        }
        return total;
    }

    // Devolvemos las reservas de solo lectura
    public List<Reserva> getReservas() {
        return Collections.unmodifiableList(reservas);
    }
}
