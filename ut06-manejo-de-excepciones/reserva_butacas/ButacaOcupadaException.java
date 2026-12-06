//Autor: JAPR
//Fecha: 06/Dic/2026
//Excepción ButacaOcupadaException.java
//Excepción comprobada que avisa de que una butaca ya está reservada; guarda la fila y el asiento.

//Carpeta a la que pertenece
package reserva_butacas;

//Nombre de la clase
public class ButacaOcupadaException extends Exception {

    // serialVersionUID: Exception es Serializable y sin él -Xlint avisa
    private static final long serialVersionUID = 1L;

    // 1.Atributos: datos extra para quien capture la excepción
    private final int fila;
    private final int asiento;

    // 2.Constructor
    public ButacaOcupadaException(int fila, int asiento) {
        // super(mensaje) guarda el texto que devuelve getMessage()
        super("La butaca " + (fila + 1) + "-" + (asiento + 1) + " ya está ocupada");
        this.fila = fila;
        this.asiento = asiento;
    }

    // 3.Getters
    public int getFila() {
        return fila;
    }

    public int getAsiento() {
        return asiento;
    }
}
