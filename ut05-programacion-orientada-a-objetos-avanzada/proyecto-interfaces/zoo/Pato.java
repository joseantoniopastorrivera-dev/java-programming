//Autor: JAPR
//Fecha: 30/Nov/2026
//Clase Pato.java: implementa dos interfaces

package zoo;

// Varias interfaces separadas por comas: el pato vuela y nada
public class Pato extends Animal implements Volador, Nadador {

    public Pato(String nombre, int edad) {
        super(nombre, edad);
    }

    @Override
    public String sonido() {
        return "¡Cuac!";
    }

    @Override
    public int racionDiaria() {
        return 150;
    }

    @Override
    public int altitudMaxima() {
        return 800;
    }

    @Override
    public int profundidadMaxima() {
        return 2;
    }
}
