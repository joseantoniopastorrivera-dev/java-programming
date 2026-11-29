//Autor: JAPR
//Fecha: 29/Nov/2026
//Excepción ReservaException.java

package reservas_hotel;

// Comprobada: el que reserva tiene que contar con que la reserva puede no ser posible
public class ReservaException extends Exception {
    private static final long serialVersionUID = 1L;

    public ReservaException(String mensaje) {
        super(mensaje);
    }
}
