//Autor: JAPR
//Fecha: 29/Nov/2026
//Excepción RegistroInvalidoException.java
//Excepción que agrupa todos los campos no válidos de un registro en una sola.

//Carpeta a la que pertenece
package registro_usuarios;

//Importamos las clases que necesitamos
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

//Nombre de la clase
public class RegistroInvalidoException extends Exception {

    // 1.Atributos
    private static final long serialVersionUID = 1L; // Número de versión que pide Serializable (las excepciones lo son)

    private final ArrayList<CampoInvalidoException> errores; // ArrayList es Serializable; List a secas no lo garantiza

    // 2.Constructor
    public RegistroInvalidoException(List<CampoInvalidoException> errores) {
        super(errores.size() + " campo(s) no válido(s)");
        this.errores = new ArrayList<>(errores); // Hacemos una copia porque la lista del validador puede seguir cambiando
    }

    // 3.Getters
    public List<CampoInvalidoException> getErrores() {
        return Collections.unmodifiableList(errores);
    }

    // 4.Métodos
    // Sobreescribimos getMessage para unir el mensaje general y el de cada campo, uno por línea
    @Override
    public String getMessage() {
        StringBuilder sb = new StringBuilder(super.getMessage());
        for (CampoInvalidoException e : errores) {
            sb.append("\n  - ").append(e.getMessage());
        }
        return sb.toString();
    }
}
