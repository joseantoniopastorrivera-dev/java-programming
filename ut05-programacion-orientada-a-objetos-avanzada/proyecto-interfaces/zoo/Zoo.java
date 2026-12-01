//Autor: JAPR
//Fecha: 30/Nov/2026
//Clase Zoo.java
//Zoo que guarda los animales y saca los voladores, los nadadores, los que tienen hambre y el que vuela más alto.

//Carpeta a la que pertenece
package zoo;

//Importamos las clases que necesitamos
import java.util.ArrayList;
import java.util.List;

//Nombre de la clase
public class Zoo {

    // 1.Atributos
    private final List<Animal> animales = new ArrayList<>();

    // 2.Métodos
    // Añadimos un animal
    public void anadir(Animal a) {
        animales.add(a);
    }

    // Devolvemos una lista de la interfaz: solo se verá lo que tienen en común los voladores
    public List<Volador> voladores() {
        List<Volador> r = new ArrayList<>();
        for (Animal a : animales) {
            if (a instanceof Volador) { // ¿Este objeto implementa Volador?
                r.add((Volador) a);
            }
        }
        return r;
    }

    // Lo mismo con los nadadores
    public List<Nadador> nadadores() {
        List<Nadador> r = new ArrayList<>();
        for (Animal a : animales) {
            if (a instanceof Nadador) {
                r.add((Nadador) a);
            }
        }
        return r;
    }

    // Devolvemos los que no han llegado a su ración
    public List<Animal> hambrientos() {
        List<Animal> r = new ArrayList<>();
        for (Animal a : animales) {
            if (a.pasaHambre()) {
                r.add(a);
            }
        }
        return r;
    }

    // Damos a cada uno lo que le falta para su ración
    public void darDeComer() {
        for (Animal a : hambrientos()) {
            a.comer(a.racionDiaria() - a.getComidoHoy());
        }
    }

    // Polimorfismo: cada animal ejecuta su propio sonido()
    public void concierto() {
        for (Animal a : animales) {
            System.out.println("  " + a.getNombre() + ": " + a.sonido());
        }
    }

    // Buscamos el volador que llega más alto
    public Volador masAlto() {
        Volador mejor = null;
        for (Volador v : voladores()) {
            if (mejor == null || v.altitudMaxima() > mejor.altitudMaxima()) {
                mejor = v;
            }
        }
        if (mejor == null) {
            throw new IllegalStateException("No hay animales voladores");
        }
        return mejor;
    }

    // Empezamos un día nuevo para todos
    public void nuevoDia() {
        for (Animal a : animales) {
            a.nuevoDia();
        }
    }
}
