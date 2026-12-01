//Autor: JAPR
//Fecha: 30/Nov/2026
//Clase abstracta Animal.java
//Padre de todos los animales del zoo: nombre, edad y lo que ha comido hoy.

//Carpeta a la que pertenece
package zoo;

//Nombre de la clase
public abstract class Animal {

    // 1.Atributos
    private final String nombre;
    private final int edad;
    private int comidoHoy = 0; // Gramos que ha comido hoy

    // 2.Constructor
    public Animal(String nombre, int edad) {
        // Comprobamos la edad
        if (edad < 0) {
            throw new IllegalArgumentException("La edad no puede ser negativa");
        }
        this.nombre = nombre;
        this.edad = edad;
    }

    // 3.Getters
    public String getNombre() { return nombre; }
    public int getEdad() { return edad; }

    // 4.Métodos abstractos: cada especie pone los suyos
    public abstract String sonido();

    public abstract int racionDiaria(); // Gramos al día: cada especie la suya

    // 5.Métodos
    // Le damos de comer
    public void comer(int gramos) {
        if (gramos <= 0) {
            throw new IllegalArgumentException("Hay que darle una cantidad positiva");
        }
        comidoHoy += gramos;
    }

    // Tiene hambre si no ha llegado a su ración
    public boolean pasaHambre() {
        return comidoHoy < racionDiaria();
    }

    public int getComidoHoy() { return comidoHoy; }

    // Empezamos un día nuevo: vuelve a no haber comido nada
    public void nuevoDia() {
        comidoHoy = 0;
    }

    // 6.toString
    @Override
    public String toString() {
        return getClass().getSimpleName() + " " + nombre + " (" + edad + " años)";
    }
}
