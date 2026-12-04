//Autor: JAPR
//Fecha: 28/Nov/2026
//Clase Agenda.java
//Agenda de contactos en un HashMap: añadir, borrar, buscar por nombre, prefijo, etiqueta o teléfono.

//Carpeta a la que pertenece
package agenda_contactos;

//Importamos las clases que necesitamos
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;

//Nombre de la clase
public class Agenda {

    // 1.Atributos
    // Guardamos la clave en minúsculas: "Ana", "ANA" y "ana" son el mismo contacto
    private final Map<String, Contacto> contactos = new HashMap<>();

    // 2.Métodos
    // Método privado que pasa el nombre a clave (sin espacios y en minúsculas)
    private static String clave(String nombre) {
        return nombre.trim().toLowerCase();
    }

    // Añadimos un contacto
    public void anadir(Contacto c) {
        // putIfAbsent (Java 8): solo inserta si la clave no existe y devuelve el valor que había
        if (contactos.putIfAbsent(clave(c.getNombre()), c) != null) {
            throw new IllegalArgumentException("Ya existe un contacto llamado " + c.getNombre());
        }
    }

    // Eliminamos un contacto; remove devuelve null si no estaba
    public boolean eliminar(String nombre) {
        return contactos.remove(clave(nombre)) != null;
    }

    // Buscamos por nombre
    public Contacto buscar(String nombre) {
        return contactos.get(clave(nombre)); // Devuelve null si no existe
    }

    // Buscamos los que empiezan por un prefijo
    public List<Contacto> buscarPorPrefijo(String prefijo) {
        List<Contacto> resultado = new ArrayList<>();
        String p = clave(prefijo);
        for (Map.Entry<String, Contacto> e : contactos.entrySet()) {
            if (e.getKey().startsWith(p)) { // La clave ya está en minúsculas
                resultado.add(e.getValue());
            }
        }
        // Ordenamos por nombre sin distinguir mayúsculas
        resultado.sort(Comparator.comparing(Contacto::getNombre, String.CASE_INSENSITIVE_ORDER));
        return resultado;
    }

    // Buscamos los que tienen una etiqueta
    public List<Contacto> conEtiqueta(String etiqueta) {
        List<Contacto> resultado = new ArrayList<>();
        for (Contacto c : contactos.values()) {
            if (c.tieneEtiqueta(etiqueta)) {
                resultado.add(c);
            }
        }
        resultado.sort(Comparator.comparing(Contacto::getNombre, String.CASE_INSENSITIVE_ORDER)); // Igual que por prefijo
        return resultado;
    }

    // Búsqueda inversa: el mapa va de nombre a contacto, así que hay que recorrerlo entero
    public Contacto quienTiene(String telefono) {
        for (Contacto c : contactos.values()) {
            if (c.tieneTelefono(telefono)) {
                return c;
            }
        }
        return null;
    }

    // Juntamos todas las etiquetas que se usan
    public Set<String> etiquetasUsadas() {
        Set<String> todas = new TreeSet<>(); // TreeSet: sin repetidos y ordenado
        for (Contacto c : contactos.values()) {
            todas.addAll(c.getEtiquetas()); // addAll añade todos los de otra colección (unión)
        }
        return todas;
    }

    // Devolvemos cuántos contactos hay
    public int tamanio() {
        return contactos.size();
    }
}
