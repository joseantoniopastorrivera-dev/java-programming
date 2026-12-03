//Autor: JAPR
//Fecha: 03/Dic/2026
//Excepción InscripcionException.java
//Error general de inscripción; es comprobada (checked), así que quien llame está obligado a tratarla.

//Carpeta a la que pertenece
package inscripcion_carrera;

//Nombre de la clase
public class InscripcionException extends Exception {

    // Número de versión para la serialización (lo pide -Xlint en las clases Serializable)
    private static final long serialVersionUID = 1L;

    // Constructor con el mensaje
    public InscripcionException(String mensaje) {
        super(mensaje);
    }
}
