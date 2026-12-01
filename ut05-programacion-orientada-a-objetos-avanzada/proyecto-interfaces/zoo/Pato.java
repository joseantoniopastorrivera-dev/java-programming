//Autor: JAPR
//Fecha: 30/Nov/2026
//Clase Pato.java
//Pato del zoo: es un Animal y además vuela y nada (implementa dos interfaces).

//Carpeta a la que pertenece
package zoo;

//Nombre de la clase
// Ponemos varias interfaces separadas por comas: el pato vuela y nada
public class Pato extends Animal implements Volador, Nadador {

    // 1.Constructor
    public Pato(String nombre, int edad) {
        super(nombre, edad);
    }

    // 2.Métodos
    // Su sonido
    @Override
    public String sonido() {
        return "¡Cuac!";
    }

    // Su ración diaria en gramos
    @Override
    public int racionDiaria() {
        return 150;
    }

    // Lo más alto que vuela, en metros (de Volador)
    @Override
    public int altitudMaxima() {
        return 800;
    }

    // Lo más hondo que bucea, en metros (de Nadador)
    @Override
    public int profundidadMaxima() {
        return 2;
    }
}
