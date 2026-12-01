//Autor: JAPR
//Fecha: 30/Nov/2026
//Clase Leon.java
//León del zoo: solo es un Animal, no vuela ni nada.

//Carpeta a la que pertenece
package zoo;

//Nombre de la clase
// Solo hereda de Animal: no implementa ninguna interfaz
public class Leon extends Animal {

    // 1.Constructor
    public Leon(String nombre, int edad) {
        super(nombre, edad);
    }

    // 2.Métodos
    // Su sonido
    @Override
    public String sonido() {
        return "¡Grrraaau!";
    }

    // Su ración diaria en gramos
    @Override
    public int racionDiaria() {
        return 7000;
    }
}
