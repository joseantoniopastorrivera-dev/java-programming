//Autor: JAPR
//Fecha: 28/Nov/2026
//Clase Biblioteca.java
//Biblioteca con libros y socios en HashMap: préstamos con límite, devoluciones, disponibles y búsqueda por autor.

//Carpeta a la que pertenece
package biblioteca_ampliada;

//Importamos las clases que necesitamos
import java.util.ArrayList;
import java.util.Collections; // Utilidades para listas: sort, reverse, max…
import java.util.Comparator;  // Indica cómo comparar dos objetos para ordenar
import java.util.HashMap;
import java.util.Map;

//Nombre de la clase
public class Biblioteca {

    // 1.Atributos
    private final Map<String, Libro> libros = new HashMap<>();  // ISBN → Libro
    private final Map<Integer, Socio> socios = new HashMap<>(); // nº de socio → Socio (Integer: los mapas no admiten int)

    // 2.Métodos
    // Añadimos un libro
    public void anadirLibro(Libro l) {
        if (libros.containsKey(l.getIsbn())) { // put() cambiaría un libro prestado por otro "disponible"
            throw new IllegalArgumentException("Ya existe un libro con ISBN " + l.getIsbn());
        }
        libros.put(l.getIsbn(), l);
    }

    // Añadimos un socio
    public void anadirSocio(Socio s) {
        if (socios.containsKey(s.getNumero())) { // put() borraría los préstamos del socio anterior
            throw new IllegalArgumentException("Ya existe el socio " + s.getNumero());
        }
        socios.put(s.getNumero(), s); // Autoboxing: el int se convierte solo en Integer
    }

    // Buscamos el socio o lanzamos un error claro si no existe
    private Socio buscarSocio(int numero) {
        Socio s = socios.get(numero);
        if (s == null) {
            throw new IllegalArgumentException("No existe el socio " + numero);
        }
        return s;
    }

    // MÉTODO PARA PRESTAR
    // Comprobamos, en este orden, el socio, el libro y el límite
    public void prestar(int numSocio, String isbn) throws LibroNoDisponibleException, LimitePrestamosException {
        Socio s = buscarSocio(numSocio);
        Libro l = libros.get(isbn);
        if (l == null) {
            throw new LibroNoDisponibleException("No existe el libro con ISBN " + isbn);
        }
        if (l.isPrestado()) {
            throw new LibroNoDisponibleException("\"" + l.getTitulo() + "\" ya está prestado");
        }
        if (!s.puedePedir()) {
            throw new LimitePrestamosException(s.getNombre(), Socio.MAX_PRESTAMOS);
        }
        // Solo cambiamos el estado cuando todas las comprobaciones han pasado
        l.setPrestado(true);
        s.anadirPrestamo(l);
    }

    // MÉTODO PARA DEVOLVER: el socio tiene que tener el libro
    public void devolver(int numSocio, String isbn) {
        Socio s = buscarSocio(numSocio);
        Libro l = libros.get(isbn);
        if (l == null || !s.quitarPrestamo(l)) { // Cortocircuito: si l es null no se llama a quitarPrestamo
            throw new IllegalArgumentException(s.getNombre() + " no tiene prestado el ISBN " + isbn);
        }
        l.setPrestado(false);
    }

    // Devolvemos los libros no prestados, ordenados por título
    public ArrayList<Libro> librosDisponibles() {
        ArrayList<Libro> resultado = new ArrayList<>();
        for (Libro l : libros.values()) {
            if (!l.isPrestado()) {
                resultado.add(l);
            }
        }
        // Comparator.comparing ordena por lo que devuelva getTitulo (referencia a método, Java 8)
        Collections.sort(resultado, Comparator.comparing(Libro::getTitulo));
        return resultado;
    }

    // Buscamos por autor sin distinguir mayúsculas
    public ArrayList<Libro> buscarPorAutor(String autor) {
        ArrayList<Libro> resultado = new ArrayList<>();
        for (Libro l : libros.values()) {
            if (l.getAutor().equalsIgnoreCase(autor)) {
                resultado.add(l);
            }
        }
        return resultado;
    }

    // Mostramos los socios por pantalla
    public void mostrarSocios() {
        for (Socio s : socios.values()) {
            System.out.println("  " + s);
        }
    }
}
