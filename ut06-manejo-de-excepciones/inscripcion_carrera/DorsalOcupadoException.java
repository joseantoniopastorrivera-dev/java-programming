//Autor: JAPR
//Fecha: 03/Dic/2026
//Excepción DorsalOcupadoException.java
//El dorsal pedido ya lo tiene otro corredor.

//Carpeta a la que pertenece
package inscripcion_carrera;

//Nombre de la clase
public class DorsalOcupadoException extends InscripcionException {

    private static final long serialVersionUID = 1L;

    // 1.Atributos
    private final int dorsal;

    // Constructor con el mensaje
    public DorsalOcupadoException(int dorsal, String ocupante) {
        super("El dorsal " + dorsal + " ya es de " + ocupante);
        this.dorsal = dorsal;
    }

    // 3.Getters
    public int getDorsal() {
        return dorsal;
    }
}
