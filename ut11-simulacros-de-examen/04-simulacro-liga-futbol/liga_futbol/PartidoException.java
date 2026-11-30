//Autor: JAPR
//Fecha: 30/Nov/2026
//Excepción PartidoException.java

package liga_futbol;

// Comprobada: quien registra un resultado debe contar con que puede no ser válido
public class PartidoException extends Exception {
    private static final long serialVersionUID = 1L;

    public PartidoException(String mensaje) {
        super(mensaje);
    }
}
