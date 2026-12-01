//Autor: JAPR
//Fecha: 28/Nov/2026
//Clase EmpleadoFijo.java
//Empleado fijo: cobra un sueldo base más un plus.

//Carpeta a la que pertenece
package nominas_ampliado;

//Nombre de la clase
public class EmpleadoFijo extends Empleado {

    // 1.Atributos
    private final double base;
    private final double plus;

    // 2.Constructor
    public EmpleadoFijo(String nombre, String dni, double base, double plus) {
        super(nombre, dni);                    // super() siempre va en la primera línea
        this.base = noNegativo(base, "La base"); // Usamos el método heredado del padre
        this.plus = noNegativo(plus, "El plus");
    }

    // 3.Métodos
    // Implementamos el método abstracto de Tributable
    @Override
    public double salarioBruto() {
        return base + plus;
    }
}
