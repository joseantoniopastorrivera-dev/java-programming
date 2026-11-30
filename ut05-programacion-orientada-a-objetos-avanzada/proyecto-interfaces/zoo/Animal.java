//Autor: JAPR
//Fecha: 30/Nov/2026
//Clase abstracta Animal.java

package zoo;

public abstract class Animal {
    private final String nombre;
    private final int edad;
    private int comidoHoy = 0; // Gramos que ha comido hoy

    public Animal(String nombre, int edad) {
        if (edad < 0) {
            throw new IllegalArgumentException("La edad no puede ser negativa");
        }
        this.nombre = nombre;
        this.edad = edad;
    }

    public String getNombre() { return nombre; }
    public int getEdad() { return edad; }

    public abstract String sonido();

    public abstract int racionDiaria(); // Gramos al día: cada especie la suya

    public void comer(int gramos) {
        if (gramos <= 0) {
            throw new IllegalArgumentException("Hay que darle una cantidad positiva");
        }
        comidoHoy += gramos;
    }

    public boolean pasaHambre() {
        return comidoHoy < racionDiaria();
    }

    public int getComidoHoy() { return comidoHoy; }

    public void nuevoDia() {
        comidoHoy = 0;
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + " " + nombre + " (" + edad + " años)";
    }
}
