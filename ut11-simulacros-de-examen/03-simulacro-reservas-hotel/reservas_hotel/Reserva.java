//Autor: JAPR
//Fecha: 29/Nov/2026
//Clase Reserva.java
//Reserva de una habitación entre dos fechas: código, noches, solapamiento e importe con descuento.

//Carpeta a la que pertenece
package reservas_hotel;

//Importamos las clases que necesitamos
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

//Nombre de la clase
public class Reserva {

    // 1.Atributos
    private static final int NOCHES_DESCUENTO = 7;
    private static final double DESCUENTO = 0.15;
    private static int siguiente = 1; // Contador común a todas las reservas para el código

    private final String codigo;
    private final Habitacion habitacion;
    private final String cliente;
    private final LocalDate entrada;
    private final LocalDate salida;
    private final int personas;

    // 2.Constructor
    // Sin public: solo el Hotel crea reservas, después de validarlas
    Reserva(Habitacion habitacion, String cliente, LocalDate entrada, LocalDate salida, int personas) {
        this.codigo = String.format("R%04d", siguiente++); // %04d: 4 cifras con ceros delante → R0001
        this.habitacion = habitacion;
        this.cliente = cliente;
        this.entrada = entrada;
        this.salida = salida;
        this.personas = personas;
    }

    // 3.Getters
    public String getCodigo() { return codigo; }
    public Habitacion getHabitacion() { return habitacion; }
    public LocalDate getEntrada() { return entrada; }
    public LocalDate getSalida() { return salida; }

    // 4.Métodos
    // Calculamos las noches. ChronoUnit.DAYS.between cuenta los días entre dos fechas (sin incluir el último)
    public long noches() {
        return ChronoUnit.DAYS.between(entrada, salida);
    }

    // Dos estancias se solapan si cada una empieza antes de que acabe la otra.
    // Usamos "<" y no "<=": el día que uno sale, otro puede entrar
    public boolean seSolapa(LocalDate otraEntrada, LocalDate otraSalida) {
        return otraEntrada.isBefore(salida) && entrada.isBefore(otraSalida);
    }

    // ¿Esa noche la habitación está ocupada? La noche del día de salida no cuenta
    public boolean ocupaLaNoche(LocalDate dia) {
        return !dia.isBefore(entrada) && dia.isBefore(salida);
    }

    // Calculamos el importe; a partir de 7 noches aplicamos el descuento
    public double importe() {
        double total = habitacion.getTipo().getPrecioNoche() * noches();
        return noches() >= NOCHES_DESCUENTO ? total * (1 - DESCUENTO) : total;
    }

    // 5.toString
    @Override
    public String toString() {
        return String.format("%s hab. %-14s %-6s %s -> %s (%d noches, %d pers.) %8.2f €",
                codigo, habitacion, cliente, entrada, salida, noches(), personas, importe());
    }
}
