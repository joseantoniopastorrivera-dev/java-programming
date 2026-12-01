//Autor: JAPR
//Fecha: 28/Nov/2026
//Clase Socio.java
//Socio de la biblioteca con la lista de libros que tiene prestados (máximo 3).

//Carpeta a la que pertenece
package biblioteca_ampliada;

//Importamos ArrayList
import java.util.ArrayList;

//Nombre de la clase
public class Socio {

    // 1.Atributos
    public static final int MAX_PRESTAMOS = 3; // Constante pública: la usa también Biblioteca
    private final int numero;
    private final String nombre;
    private final ArrayList<Libro> prestados = new ArrayList<>(); // Libros que tiene ahora

    // 2.Constructor
    public Socio(int numero, String nombre) {
        this.numero = numero;
        this.nombre = nombre;
    }

    // 3.Getters
    public int getNumero() { return numero; }
    public String getNombre() { return nombre; }

    // 4.Métodos
    // ¿Puede llevarse otro libro?
    public boolean puedePedir() {
        return prestados.size() < MAX_PRESTAMOS; // size() dice cuántos elementos hay
    }

    // Visibilidad de paquete: solo Biblioteca cambia la lista
    void anadirPrestamo(Libro l) {
        prestados.add(l);
    }

    // remove(Object) usa equals(): por eso Libro redefine equals con el ISBN
    boolean quitarPrestamo(Libro l) {
        return prestados.remove(l); // Devuelve true si lo encontró y lo quitó
    }

    // 5.toString
    @Override
    public String toString() {
        return "Socio " + numero + " - " + nombre + " | Prestados: " + prestados.size() + "/" + MAX_PRESTAMOS;
    }
}
