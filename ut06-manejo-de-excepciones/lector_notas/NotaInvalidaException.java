//Autor: JAPR
//Fecha: 01/Dic/2026
//Excepción NotaInvalidaException.java
//Excepción comprobada para una línea de notas mal escrita; guarda el número de línea.

//Carpeta a la que pertenece
package lector_notas;

//Nombre de la clase
public class NotaInvalidaException extends Exception {

    // 1.Atributos
    private static final long serialVersionUID = 1L; // Número de versión que pide Serializable (las excepciones lo son)

    private final int linea;

    // 2.Constructores
    public NotaInvalidaException(int linea, String motivo) {
        super("Línea " + linea + ": " + motivo);
        this.linea = linea;
    }

    // Con causa: guardamos el NumberFormatException original
    public NotaInvalidaException(int linea, String motivo, Throwable causa) {
        super("Línea " + linea + ": " + motivo, causa);
        this.linea = linea;
    }

    // 3.Getters
    public int getLinea() {
        return linea;
    }
}
