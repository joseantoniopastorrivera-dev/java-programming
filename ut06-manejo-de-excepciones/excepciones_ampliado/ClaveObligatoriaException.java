//Autor: JAPR
//Fecha: 28/Nov/2026
//Excepción ClaveObligatoriaException.java
//Excepción hija que se lanza cuando falta una clave obligatoria del fichero de configuración.

//Carpeta a la que pertenece
package excepciones_ampliado;

//Nombre de la clase
// Hereda de ConfiguracionException: un catch (ConfiguracionException e) también la captura
public class ClaveObligatoriaException extends ConfiguracionException {

    // 1.Atributos
    private static final long serialVersionUID = 1L; // Número de versión que pide Serializable (las excepciones lo son)

    private final String clave; // Dato extra: quien la capture puede saber qué clave faltaba

    // 2.Constructor
    public ClaveObligatoriaException(String clave) {
        super("Falta la clave obligatoria \"" + clave + "\"");
        this.clave = clave;
    }

    // 3.Getters
    public String getClave() {
        return clave;
    }
}
