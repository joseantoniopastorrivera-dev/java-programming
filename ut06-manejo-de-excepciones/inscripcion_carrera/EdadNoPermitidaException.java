//Autor: JAPR
//Fecha: 03/Dic/2026
//Excepción EdadNoPermitidaException.java
//El corredor no tiene la edad mínima; guarda los dos datos para poder informar.

//Carpeta a la que pertenece
package inscripcion_carrera;

//Nombre de la clase
public class EdadNoPermitidaException extends InscripcionException {

    private static final long serialVersionUID = 1L;

    // 1.Atributos
    private final int edad;
    private final int minima;

    // Constructor con el mensaje
    public EdadNoPermitidaException(int edad, int minima) {
        super("Edad " + edad + " no permitida: la mínima es " + minima);
        this.edad = edad;
        this.minima = minima;
    }

    // 3.Getters
    public int getEdad() {
        return edad;
    }

    public int getMinima() {
        return minima;
    }
}
