//Autor: JAPR
//Fecha: 28/Nov/2026
//Excepción ConfiguracionException.java
//Excepción base de los errores de configuración, con constructor para encadenar la causa original.

//Carpeta a la que pertenece
package excepciones_ampliado;

//Nombre de la clase
// Excepción base de la jerarquía: se puede capturar ella sola para tratar todos los errores de configuración
public class ConfiguracionException extends Exception {
    private static final long serialVersionUID = 1L; // Número de versión que pide Serializable (las excepciones lo son)

    // 1.Constructores
    // Solo mensaje: para errores que detecta nuestro propio código
    public ConfiguracionException(String mensaje) {
        super(mensaje);
    }

    // Mensaje y causa: envolvemos otra excepción sin perderla (excepción encadenada).
    // Throwable es la superclase de todas las excepciones y errores
    public ConfiguracionException(String mensaje, Throwable causa) {
        super(mensaje, causa); // La causa queda disponible con getCause()
    }
}
