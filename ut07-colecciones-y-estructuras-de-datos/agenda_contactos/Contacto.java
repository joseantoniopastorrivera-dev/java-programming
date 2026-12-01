//Autor: JAPR
//Fecha: 28/Nov/2026
//Clase Contacto.java
//Contacto de la agenda con su lista de teléfonos (sin repetir) y su conjunto de etiquetas.

//Carpeta a la que pertenece
package agenda_contactos;

//Importamos las clases que necesitamos
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

//Nombre de la clase
public class Contacto {

    // 1.Atributos
    private final String nombre;
    private final List<String> telefonos = new ArrayList<>(); // List: admite orden y repetidos (pero los evitamos)
    private final Set<String> etiquetas = new HashSet<>();    // Set: no admite repetidos

    // 2.Constructor
    public Contacto(String nombre) {
        this.nombre = nombre;
    }

    // 3.Getters
    public String getNombre() { return nombre; }

    // 4.Métodos
    // MÉTODO PARA AÑADIR TELÉFONO
    public void anadirTelefono(String telefono) {
        String limpio = telefono.replace(" ", ""); // Quitamos los espacios: "600 11 22 33" → "600112233"
        if (!limpio.matches("\\d{9,12}")) {        // {9,12}: entre 9 y 12 dígitos
            throw new IllegalArgumentException("Teléfono no válido: " + telefono);
        }
        if (!telefonos.contains(limpio)) { // En una List hay que evitar los repetidos a mano
            telefonos.add(limpio);
        }
    }

    // Añadimos una etiqueta en minúsculas
    public void etiquetar(String etiqueta) {
        etiquetas.add(etiqueta.toLowerCase()); // Si ya estaba, add no hace nada (devuelve false)
    }

    // Comprobamos si tiene un teléfono
    public boolean tieneTelefono(String telefono) {
        return telefonos.contains(telefono.replace(" ", ""));
    }

    // Comprobamos si tiene una etiqueta
    public boolean tieneEtiqueta(String etiqueta) {
        return etiquetas.contains(etiqueta.toLowerCase()); // contains en un HashSet es muy rápido
    }

    // Devolvemos vistas de solo lectura: desde fuera no se puede modificar la lista interna
    public List<String> getTelefonos() { return Collections.unmodifiableList(telefonos); }
    public Set<String> getEtiquetas() { return Collections.unmodifiableSet(etiquetas); }

    // 5.toString
    @Override
    public String toString() {
        return nombre + " " + telefonos + " " + etiquetas; // Las colecciones ya tienen su toString: [a, b]
    }
}
