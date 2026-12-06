//Autor: JAPR
//Fecha: 06/Dic/2026
//Clase Alumno.java
//Alumno identificado por su DNI: dos alumnos con el mismo DNI son el mismo aunque el nombre esté escrito distinto.

//Carpeta a la que pertenece
package matricula_alumnos;

//Nombre de la clase
public class Alumno {

    // 1.Atributos
    private final String dni;
    private final String nombre;

    // 2.Constructor
    public Alumno(String dni, String nombre) {
        if (dni == null || !dni.trim().toUpperCase().matches("\\d{8}[A-Z]")) {
            throw new IllegalArgumentException("DNI con formato no válido: " + dni);
        }
        // Guardamos el DNI en mayúsculas para que "12345678a" y "12345678A" sean iguales
        this.dni = dni.trim().toUpperCase();
        this.nombre = nombre;
    }

    // 3.equals y hashCode: los dos a la vez y con los mismos atributos
    // Sin ellos, HashSet y HashMap tratarían como distintos dos objetos con el mismo DNI
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;                   // Es el mismo objeto
        if (!(o instanceof Alumno)) return false;     // Es null o de otra clase
        Alumno otro = (Alumno) o;
        return dni.equals(otro.dni);
    }

    @Override
    public int hashCode() {
        return dni.hashCode(); // Si equals da true, el hashCode tiene que coincidir
    }

    // 4.Getters
    public String getDni() {
        return dni;
    }

    public String getNombre() {
        return nombre;
    }

    // 5.toString
    @Override
    public String toString() {
        return nombre + " (" + dni + ")";
    }
}
