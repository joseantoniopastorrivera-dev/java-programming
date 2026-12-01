//Autor: JAPR
//Fecha: 30/Nov/2026
//Clase Aguila.java
//Águila del zoo: es un Animal y además vuela.

//Carpeta a la que pertenece
package zoo;

//Nombre de la clase
// extends una clase e implements una interfaz
public class Aguila extends Animal implements Volador {

    // 1.Constructor
    public Aguila(String nombre, int edad) {
        super(nombre, edad);
    }

    // 2.Métodos
    // Su sonido
    @Override
    public String sonido() {
        return "¡Kiii!";
    }

    // Su ración diaria en gramos
    @Override
    public int racionDiaria() {
        return 400;
    }

    // Lo más alto que vuela, en metros
    @Override
    public int altitudMaxima() {
        return 3000;
    }
}
