//Autor: JAPR
//Fecha: 29/Nov/2026
//Excepción ReservaException.java
//Excepción comprobada para cuando una reserva no se puede hacer.

//Carpeta a la que pertenece
package reservas_hotel;

//Nombre de la clase
// Comprobada: el que reserva tiene que contar con que la reserva puede no ser posible
public class ReservaException extends Exception {
    private static final long serialVersionUID = 1L;

    // Constructor con el mensaje
    public ReservaException(String mensaje) {
        super(mensaje);
    }
}
