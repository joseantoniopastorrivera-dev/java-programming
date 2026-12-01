//Autor: JAPR
//Fecha: 01/Dic/2026
//Clase Revista.java

package biblioteca_multimedia;

// Hereda de Recurso pero NO implementa Prestable: solo se consulta en sala
public class Revista extends Recurso {
    private final int numero;

    public Revista(String codigo, String titulo, int anio, int numero) {
        super(codigo, titulo, anio);
        this.numero = numero;
    }

    @Override
    public String ficha() {
        return "Revista nº " + numero + " (solo en sala)";
    }
}
