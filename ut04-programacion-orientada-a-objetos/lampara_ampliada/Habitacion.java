//Autor: JAPR
//Fecha: 28/Nov/2026
//Clase Habitacion.java
//Habitación que agrupa lámparas y las enciende, apaga o cambia de modo todas a la vez.

//Carpeta a la que pertenece
package lampara_ampliada;

//Importamos ArrayList
import java.util.ArrayList;

//Nombre de la clase
public class Habitacion {

    // 1.Atributos
    private final String nombre;
    // Composición: la habitación "tiene" lámparas
    private final ArrayList<Lampara> lamparas = new ArrayList<>();

    // 2.Constructor
    public Habitacion(String nombre) {
        this.nombre = nombre;
    }

    // 3.Métodos
    // Añadimos una lámpara
    public void anadir(Lampara l) {
        lamparas.add(l);
    }

    // Encendemos todas
    public void encenderTodas() {
        for (Lampara l : lamparas) { // Delegamos en cada lámpara: Habitacion no toca sus atributos
            l.encender();
        }
    }

    // Apagamos todas
    public void apagarTodas() {
        for (Lampara l : lamparas) {
            l.apagar();
        }
    }

    // Aplicamos el mismo modo a todas
    public void aplicarModo(ModoLuz modo) {
        for (Lampara l : lamparas) {
            l.aplicarModo(modo);
        }
    }

    // Usamos todas durante unas horas
    public void usar(double horas) {
        for (Lampara l : lamparas) {
            l.usar(horas);
        }
    }

    // Sumamos el consumo de todas
    public double consumoTotal() {
        double total = 0;
        for (Lampara l : lamparas) {
            total += l.getConsumoWh();
        }
        return total;
    }

    // Mostramos la habitación y sus lámparas por pantalla
    public void mostrar() {
        System.out.println("Habitación: " + nombre);
        for (Lampara l : lamparas) {
            System.out.println("  " + l);
        }
    }
}
