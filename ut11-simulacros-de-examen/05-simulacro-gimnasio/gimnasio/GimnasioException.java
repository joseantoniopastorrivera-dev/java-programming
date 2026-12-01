//Autor: JAPR
//Fecha: 01/Dic/2026
//Excepción GimnasioException.java
//Excepción comprobada para cualquier operación del gimnasio que no está permitida.

//Carpeta a la que pertenece
package gimnasio;

//Nombre de la clase
// Comprobada: cualquier operación del gimnasio puede no estar permitida y hay que tratarlo
public class GimnasioException extends Exception {
    private static final long serialVersionUID = 1L;

    // Constructor con el mensaje
    public GimnasioException(String mensaje) {
        super(mensaje);
    }
}
