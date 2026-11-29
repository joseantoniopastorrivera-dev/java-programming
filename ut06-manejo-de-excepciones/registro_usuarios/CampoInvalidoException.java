//Autor: JAPR
//Fecha: 29/Nov/2026
//Excepción CampoInvalidoException.java

package registro_usuarios;

public class CampoInvalidoException extends Exception {
    private static final long serialVersionUID = 1L;

    private final String campo; // Qué campo del formulario falló

    public CampoInvalidoException(String campo, String motivo) {
        super(campo + ": " + motivo);
        this.campo = campo;
    }

    public String getCampo() {
        return campo;
    }
}
