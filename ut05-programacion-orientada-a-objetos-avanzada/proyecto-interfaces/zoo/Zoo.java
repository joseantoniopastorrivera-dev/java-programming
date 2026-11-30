//Autor: JAPR
//Fecha: 30/Nov/2026
//Clase Zoo.java

package zoo;

import java.util.ArrayList;
import java.util.List;

public class Zoo {
    private final List<Animal> animales = new ArrayList<>();

    public void anadir(Animal a) {
        animales.add(a);
    }

    // Una lista de la interfaz: solo se verá lo que tienen en común los voladores
    public List<Volador> voladores() {
        List<Volador> r = new ArrayList<>();
        for (Animal a : animales) {
            if (a instanceof Volador) { // ¿Este objeto implementa Volador?
                r.add((Volador) a);
            }
        }
        return r;
    }

    public List<Nadador> nadadores() {
        List<Nadador> r = new ArrayList<>();
        for (Animal a : animales) {
            if (a instanceof Nadador) {
                r.add((Nadador) a);
            }
        }
        return r;
    }

    public List<Animal> hambrientos() {
        List<Animal> r = new ArrayList<>();
        for (Animal a : animales) {
            if (a.pasaHambre()) {
                r.add(a);
            }
        }
        return r;
    }

    // Da a cada uno lo que le falta para su ración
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

    public void nuevoDia() {
        for (Animal a : animales) {
            a.nuevoDia();
        }
    }
}
