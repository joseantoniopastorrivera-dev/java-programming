//Autor: JAPR
//Fecha: 03/Dic/2026
//Clase Registro.java
//Registro de operaciones que se cierra solo al acabar un try-with-resources.

//Carpeta a la que pertenece
package almacen_stock;

//Nombre de la clase
public class Registro implements AutoCloseable {

    // 1.Atributos
    private int correctas;
    private int erroneas;
    private boolean cerrado;

    // 4.Métodos
    public void ok(String texto) {
        correctas++;
        System.out.println("  [OK]    " + texto);
    }

    public void error(String texto) {
        erroneas++;
        System.out.println("  [ERROR] " + texto);
    }

    public boolean estaCerrado() {
        return cerrado;
    }

    // MÉTODO CLOSE: Java lo llama solo al salir del try-with-resources, aunque haya una excepción
    @Override
    public void close() {
        cerrado = true;
        System.out.println("Registro cerrado: " + correctas + " correctas, " + erroneas + " con error");
    }
}
