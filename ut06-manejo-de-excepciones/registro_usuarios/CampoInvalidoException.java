//Autor: JAPR
//Fecha: 29/Nov/2026
//Excepción CampoInvalidoException.java
//Excepción de un campo del formulario de registro que no es válido; guarda qué campo ha fallado.

//Carpeta a la que pertenece
package registro_usuarios;

//Nombre de la clase
public class CampoInvalidoException extends Exception {

    // 1.Atributos
    private static final long serialVersionUID = 1L; // Número de versión que pide Serializable (las excepciones lo son)

    private final String campo; // Qué campo del formulario falló

    // 2.Constructor
    public CampoInvalidoException(String campo, String motivo) {
        super(campo + ": " + motivo);
        this.campo = campo;
    }

    // 3.Getters
    public String getCampo() {
        return campo;
    }
}
