//Autor: JAPR
//Fecha: 28/Nov/2026
//Excepción DniInvalidoException.java
//Excepción comprobada para un DNI mal escrito o con la letra incorrecta.

//Carpeta a la que pertenece
package dni_ampliado;

//Nombre de la clase
// Comprobada: quien registre un DNI tiene que decidir qué hacer si es incorrecto
public class DniInvalidoException extends Exception {
    private static final long serialVersionUID = 1L;

    // Constructor: juntamos el DNI recibido y el motivo en un solo mensaje
    public DniInvalidoException(String dni, String motivo) {
        super("DNI \"" + dni + "\" no válido: " + motivo);
    }
}
