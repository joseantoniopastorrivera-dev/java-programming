//Autor: JAPR
//Fecha: 01/Dic/2026
//Excepción NotaInvalidaException.java

package lector_notas;

public class NotaInvalidaException extends Exception {
    private static final long serialVersionUID = 1L;

    private final int linea;

    public NotaInvalidaException(int linea, String motivo) {
        super("Línea " + linea + ": " + motivo);
        this.linea = linea;
    }

    // Con causa: guarda el NumberFormatException original
    public NotaInvalidaException(int linea, String motivo, Throwable causa) {
        super("Línea " + linea + ": " + motivo, causa);
        this.linea = linea;
    }

    public int getLinea() {
        return linea;
    }
}
