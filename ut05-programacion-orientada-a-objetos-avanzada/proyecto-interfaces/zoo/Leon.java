//Autor: JAPR
//Fecha: 30/Nov/2026
//Clase Leon.java

package zoo;

// Solo hereda de Animal: no vuela ni nada
public class Leon extends Animal {

    public Leon(String nombre, int edad) {
        super(nombre, edad);
    }

    @Override
    public String sonido() {
        return "¡Grrraaau!";
    }

    @Override
    public int racionDiaria() {
        return 7000;
    }
}
