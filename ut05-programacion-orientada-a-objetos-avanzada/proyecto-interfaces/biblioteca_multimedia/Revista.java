//Autor: JAPR
//Fecha: 01/Dic/2026
//Clase Revista.java
//Revista de la biblioteca: es un Recurso, pero solo se consulta en sala.

//Carpeta a la que pertenece
package biblioteca_multimedia;

//Nombre de la clase
// Hereda de Recurso pero NO implementa Prestable: solo se consulta en sala
public class Revista extends Recurso {

    // 1.Atributos
    private final int numero;

    // 2.Constructor
    public Revista(String codigo, String titulo, int anio, int numero) {
        super(codigo, titulo, anio);
        this.numero = numero;
    }

    // 3.Métodos
    // Escribimos la ficha de la revista
    @Override
    public String ficha() {
        return "Revista nº " + numero + " (solo en sala)";
    }
}
