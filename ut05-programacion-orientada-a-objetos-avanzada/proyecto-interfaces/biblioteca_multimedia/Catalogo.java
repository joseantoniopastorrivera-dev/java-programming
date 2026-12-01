//Autor: JAPR
//Fecha: 01/Dic/2026
//Clase Catalogo.java

package biblioteca_multimedia;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class Catalogo {
    private final Map<String, Recurso> recursos = new LinkedHashMap<>(); // Código → recurso, en orden de alta

    public void anadir(Recurso r) {
        if (recursos.putIfAbsent(r.getCodigo(), r) != null) {
            throw new IllegalArgumentException("Código repetido: " + r.getCodigo());
        }
    }

    public Recurso buscarPorCodigo(String codigo) {
        Recurso r = recursos.get(codigo);
        if (r == null) {
            throw new IllegalArgumentException("No existe el código " + codigo);
        }
        return r;
    }

    public List<Recurso> buscarPorTitulo(String texto) {
        List<Recurso> r = new ArrayList<>();
        for (Recurso x : recursos.values()) {
            if (x.getTitulo().toLowerCase().contains(texto.toLowerCase())) {
                r.add(x);
            }
        }
        return r;
    }

    // Disponibles: los que se pueden prestar y no están prestados
    public List<Recurso> disponibles() {
        List<Recurso> r = new ArrayList<>();
        for (Recurso x : recursos.values()) {
            if (x instanceof Prestable && !((Prestable) x).isPrestado()) {
                r.add(x);
            }
        }
        return r;
    }

    // Devuelve los días de préstamo
    public int prestar(String codigo) {
        Recurso r = buscarPorCodigo(codigo);
        if (!(r instanceof Prestable)) {
            throw new UnsupportedOperationException("\"" + r.getTitulo() + "\" no se puede prestar");
        }
        Prestable p = (Prestable) r;
        p.prestar(); // Puede lanzar IllegalStateException si ya estaba prestado
        return p.diasPrestamo();
    }

    public void devolver(String codigo) {
        Recurso r = buscarPorCodigo(codigo);
        if (!(r instanceof Prestable)) {
            throw new UnsupportedOperationException("\"" + r.getTitulo() + "\" no se presta");
        }
        ((Prestable) r).devolver();
    }

    public void mostrar() {
        for (Recurso r : recursos.values()) {
            System.out.println("  " + r);
        }
    }
}
