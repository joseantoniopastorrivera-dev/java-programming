//Autor: JAPR
//Fecha: 30/Nov/2026
//Excepción PartidoException.java
//Excepción comprobada para un partido que no se puede registrar.

//Carpeta a la que pertenece
package liga_futbol;

//Nombre de la clase
// Comprobada: quien registra un resultado tiene que contar con que puede no ser válido
public class PartidoException extends Exception {
    private static final long serialVersionUID = 1L;

    // Constructor con el mensaje
    public PartidoException(String mensaje) {
        super(mensaje);
    }
}
