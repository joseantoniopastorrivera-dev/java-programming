//Autor: JAPR
//Fecha: 29/Nov/2026
//Excepción RegistroInvalidoException.java: agrupa varios errores

package registro_usuarios;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class RegistroInvalidoException extends Exception {
    private static final long serialVersionUID = 1L;

    private final ArrayList<CampoInvalidoException> errores; // ArrayList es Serializable; List a secas no lo garantiza

    public RegistroInvalidoException(List<CampoInvalidoException> errores) {
        super(errores.size() + " campo(s) no válido(s)");
        this.errores = new ArrayList<>(errores); // Copia: la lista del validador puede seguir cambiando
    }

    public List<CampoInvalidoException> getErrores() {
        return Collections.unmodifiableList(errores);
    }

    // Une el mensaje general y el de cada campo, uno por línea
    @Override
    public String getMessage() {
        StringBuilder sb = new StringBuilder(super.getMessage());
        for (CampoInvalidoException e : errores) {
            sb.append("\n  - ").append(e.getMessage());
        }
        return sb.toString();
    }
}
