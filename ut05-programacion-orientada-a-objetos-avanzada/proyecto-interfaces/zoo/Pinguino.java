//Autor: JAPR
//Fecha: 30/Nov/2026
//Clase Pinguino.java

package zoo;

public class Pinguino extends Animal implements Nadador {

    public Pinguino(String nombre, int edad) {
        super(nombre, edad);
    }

    @Override
    public String sonido() {
        return "¡Kaaa!";
    }

    @Override
    public int racionDiaria() {
        return 1000;
    }

    @Override
    public int profundidadMaxima() {
        return 250;
    }

    // Redefine el método default de la interfaz
    @Override
    public String nadar() {
        return "nada a toda velocidad y " + Nadador.super.nadar(); // Interfaz.super.metodo(): llama al default original
    }
}
