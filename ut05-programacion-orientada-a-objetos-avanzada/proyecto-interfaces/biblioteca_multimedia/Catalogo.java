//Autor: JAPR
//Fecha: 01/Dic/2026
//Clase Catalogo.java
//Catálogo de la biblioteca: añadir, buscar, ver los disponibles, prestar y devolver recursos.

//Carpeta a la que pertenece
package biblioteca_multimedia;

//Importamos las clases que necesitamos
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

//Nombre de la clase
public class Catalogo {

    // 1.Atributos
    private final Map<String, Recurso> recursos = new LinkedHashMap<>(); // Código → recurso, en orden de alta

    // 2.Métodos
    // Añadimos un recurso. putIfAbsent devuelve el que ya había, así detectamos el código repetido
    public void anadir(Recurso r) {
        if (recursos.putIfAbsent(r.getCodigo(), r) != null) {
            throw new IllegalArgumentException("Código repetido: " + r.getCodigo());
        }
    }

    // Buscamos por código
    public Recurso buscarPorCodigo(String codigo) {
        Recurso r = recursos.get(codigo);
        if (r == null) {
            throw new IllegalArgumentException("No existe el código " + codigo);
        }
        return r;
    }

    // Buscamos los que contienen el texto en el título, sin distinguir mayúsculas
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

    // MÉTODO PARA PRESTAR
    // Devolvemos los días de préstamo
    public int prestar(String codigo) {
        Recurso r = buscarPorCodigo(codigo);
        // Comprobamos que se puede prestar
        if (!(r instanceof Prestable)) {
            throw new UnsupportedOperationException("\"" + r.getTitulo() + "\" no se puede prestar");
        }
        Prestable p = (Prestable) r;
        p.prestar(); // Puede lanzar IllegalStateException si ya estaba prestado
        return p.diasPrestamo();
    }

    // MÉTODO PARA DEVOLVER
    public void devolver(String codigo) {
        Recurso r = buscarPorCodigo(codigo);
        if (!(r instanceof Prestable)) {
            throw new UnsupportedOperationException("\"" + r.getTitulo() + "\" no se presta");
        }
        ((Prestable) r).devolver();
    }

    // Mostramos el catálogo por pantalla
    public void mostrar() {
        for (Recurso r : recursos.values()) {
            System.out.println("  " + r);
        }
    }
}
