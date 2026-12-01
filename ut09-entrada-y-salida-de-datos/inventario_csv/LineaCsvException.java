//Autor: JAPR
//Fecha: 28/Nov/2026
//Excepción LineaCsvException.java
//Excepción comprobada para una línea del CSV que no se puede convertir en producto.

//Carpeta a la que pertenece
package inventario_csv;

//Nombre de la clase
public class LineaCsvException extends Exception {
    private static final long serialVersionUID = 1L;

    // Constructores
    public LineaCsvException(String mensaje) {
        super(mensaje);
    }

    // Con causa, para no perder el NumberFormatException original
    public LineaCsvException(String mensaje, Throwable causa) {
        super(mensaje, causa);
    }
}
