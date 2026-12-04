//Autor: JAPR
//Fecha: 01/Dic/2026
//Clase Preferencias.java
//Preferencias del programa guardadas con Properties: valores por defecto, validación, guardar y cargar.

//Carpeta a la que pertenece
package preferencias_properties;

//Importamos las clases que necesitamos
import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

//Nombre de la clase
public class Preferencias {

    // 1.Atributos
    private static final Properties DEFECTO = new Properties();

    // Bloque static: se ejecuta una sola vez, al cargar la clase. Sirve para rellenar constantes complejas
    static {
        DEFECTO.setProperty("idioma", "es");
        DEFECTO.setProperty("tema", "claro");
        DEFECTO.setProperty("letra", "14");
        DEFECTO.setProperty("sonido", "true");
    }

    // new Properties(DEFECTO): si una clave no está aquí, getProperty la busca en DEFECTO
    private Properties props = new Properties(DEFECTO);

    // 2.Getters
    // Si el idioma guardado no es un código de dos letras, devolvemos el de defecto (como hace setIdioma al validar)
    public String getIdioma() {
        String i = props.getProperty("idioma");
        return i.matches("[a-z]{2}") ? i : DEFECTO.getProperty("idioma");
    }

    // Si el tema guardado no es válido, devolvemos el de defecto
    public String getTema() {
        String t = props.getProperty("tema");
        return t.equals("claro") || t.equals("oscuro") ? t : DEFECTO.getProperty("tema");
    }

    // Un valor estropeado en el fichero no debe romper el programa: usamos el de defecto
    public int getTamanoLetra() {
        try {
            int n = Integer.parseInt(props.getProperty("letra").trim());
            return n >= 8 && n <= 40 ? n : Integer.parseInt(DEFECTO.getProperty("letra"));
        } catch (NumberFormatException e) {
            return Integer.parseInt(DEFECTO.getProperty("letra"));
        }
    }

    public boolean isSonido() {
        return Boolean.parseBoolean(props.getProperty("sonido")); // Cualquier cosa que no sea "true" es false
    }

    // 3.Setters (validan antes de guardar)
    public void setIdioma(String idioma) {
        if (!idioma.matches("[a-z]{2}")) { // Código de dos letras: es, en, fr…
            throw new IllegalArgumentException("Idioma no válido: " + idioma);
        }
        props.setProperty("idioma", idioma);
    }

    public void setTema(String tema) {
        if (!tema.equals("claro") && !tema.equals("oscuro")) {
            throw new IllegalArgumentException("Tema no válido: " + tema);
        }
        props.setProperty("tema", tema);
    }

    public void setTamanoLetra(int n) {
        if (n < 8 || n > 40) {
            throw new IllegalArgumentException("Tamaño de letra fuera de 8-40: " + n);
        }
        props.setProperty("letra", String.valueOf(n));
    }

    public void setSonido(boolean activo) {
        props.setProperty("sonido", String.valueOf(activo));
    }

    // 4.Métodos
    // Volvemos a los valores por defecto
    public void restablecer() {
        props = new Properties(DEFECTO); // Solo quedan los valores por defecto
    }

    // MÉTODO PARA GUARDAR
    // store escribe "clave=valor" y una cabecera con comentario y fecha. Con Writer controlamos la codificación
    public void guardar(Path fichero) throws IOException {
        try (Writer w = Files.newBufferedWriter(fichero, StandardCharsets.UTF_8)) {
            props.store(w, "Preferencias del programa de ejemplo");
        }
    }

    // MÉTODO PARA CARGAR
    public void cargar(Path fichero) throws IOException {
        if (!Files.exists(fichero)) {
            return; // Primera ejecución: no hay fichero y usamos los valores por defecto
        }
        try (Reader r = Files.newBufferedReader(fichero, StandardCharsets.UTF_8)) {
            props.load(r);
        }
    }

    // 5.toString
    @Override
    public String toString() {
        return "idioma=" + getIdioma() + ", tema=" + getTema() + ", letra=" + getTamanoLetra() + ", sonido=" + isSonido();
    }
}
