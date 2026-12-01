//Autor: JAPR
//Fecha: 30/Nov/2026
//Clase Pinguino.java
//Pingüino del zoo: es un Animal que nada y redefine la forma de nadar.

//Carpeta a la que pertenece
package zoo;

//Nombre de la clase
public class Pinguino extends Animal implements Nadador {

    // 1.Constructor
    public Pinguino(String nombre, int edad) {
        super(nombre, edad);
    }

    // 2.Métodos
    // Su sonido
    @Override
    public String sonido() {
        return "¡Kaaa!";
    }

    // Su ración diaria en gramos
    @Override
    public int racionDiaria() {
        return 1000;
    }

    // Lo más hondo que bucea, en metros
    @Override
    public int profundidadMaxima() {
        return 250;
    }

    // Redefinimos el método default de la interfaz
    @Override
    public String nadar() {
        return "nada a toda velocidad y " + Nadador.super.nadar(); // Interfaz.super.metodo() llama al default original
    }
}
