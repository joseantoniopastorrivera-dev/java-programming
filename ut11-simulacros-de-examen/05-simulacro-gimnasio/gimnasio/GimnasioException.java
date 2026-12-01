//Autor: JAPR
//Fecha: 01/Dic/2026
//Excepción GimnasioException.java

package gimnasio;

// Comprobada: cualquier operación del gimnasio puede no estar permitida y hay que tratarlo
public class GimnasioException extends Exception {
    private static final long serialVersionUID = 1L;

    public GimnasioException(String mensaje) {
        super(mensaje);
    }
}
