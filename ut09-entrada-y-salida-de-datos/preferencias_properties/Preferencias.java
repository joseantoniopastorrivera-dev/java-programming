//Autor: JAPR
//Fecha: 01/Dic/2026
//Clase Preferencias.java con Properties

package preferencias_properties;

import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

public class Preferencias {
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

    public String getIdioma() {
        return props.getProperty("idioma");
    }

    public String getTema() {
        String t = props.getProperty("tema");
        return t.equals("claro") || t.equals("oscuro") ? t : DEFECTO.getProperty("tema");
    }

    // Un valor estropeado en el fichero no debe romper el programa: se usa el de defecto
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

    public void restablecer() {
        props = new Properties(DEFECTO); // Solo quedan los valores por defecto
    }

    // store escribe "clave=valor" y una cabecera con comentario y fecha. Con Writer se controla la codificación
    public void guardar(Path fichero) throws IOException {
        try (Writer w = Files.newBufferedWriter(fichero, StandardCharsets.UTF_8)) {
            props.store(w, "Preferencias del programa de ejemplo");
        }
    }

    public void cargar(Path fichero) throws IOException {
        if (!Files.exists(fichero)) {
            return; // Primera ejecución: no hay fichero y se usan los valores por defecto
        }
        try (Reader r = Files.newBufferedReader(fichero, StandardCharsets.UTF_8)) {
            props.load(r);
        }
    }

    @Override
    public String toString() {
        return "idioma=" + getIdioma() + ", tema=" + getTema() + ", letra=" + getTamanoLetra() + ", sonido=" + isSonido();
    }
}
