//Autor: JAPR
//Fecha: 30/Nov/2026
//Clase Aguila.java

package zoo;

// extends una clase e implements una interfaz
public class Aguila extends Animal implements Volador {

    public Aguila(String nombre, int edad) {
        super(nombre, edad);
    }

    @Override
    public String sonido() {
        return "¡Kiii!";
    }

    @Override
    public int racionDiaria() {
        return 400;
    }

    @Override
    public int altitudMaxima() {
        return 3000;
    }
}
