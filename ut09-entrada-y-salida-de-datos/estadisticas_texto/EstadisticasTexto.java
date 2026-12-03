//Autor: JAPR
//Fecha: 03/Dic/2026
//Clase EstadisticasTexto.java
//Cuenta líneas, palabras y caracteres de un fichero de texto, como el comando wc.

//Carpeta a la que pertenece
package estadisticas_texto;

//Importamos las clases que necesitamos
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;

//Nombre de la clase
public class EstadisticasTexto {

    // 1.Atributos (los resultados del último análisis)
    private int lineas;
    private int palabras;
    private int caracteres;
    private int vacias;
    private int lineaMasLarga;
    private int longitudMaxima;

    // 3.Getters
    public int getLineas() { return lineas; }
    public int getPalabras() { return palabras; }
    public int getCaracteres() { return caracteres; }
    public int getVacias() { return vacias; }
    public int getLineaMasLarga() { return lineaMasLarga; }

    // 4.Métodos
    // MÉTODO ANALIZAR
    public void analizar(File f) throws IOException {
        if (!f.exists()) {
            throw new FileNotFoundException("No existe " + f.getName());
        }
        lineas = palabras = caracteres = vacias = lineaMasLarga = longitudMaxima = 0;
        // try-with-resources: el lector se cierra solo al terminar, aunque haya un error
        try (BufferedReader br = new BufferedReader(
                new InputStreamReader(new FileInputStream(f), StandardCharsets.UTF_8))) {
            String linea;
            // readLine devuelve null cuando se acaba el fichero
            while ((linea = br.readLine()) != null) {
                lineas++;
                caracteres += linea.length();
                if (linea.trim().isEmpty()) {
                    vacias++;
                } else {
                    palabras += linea.trim().split("\\s+").length;
                }
                if (linea.length() > longitudMaxima) {
                    longitudMaxima = linea.length();
                    lineaMasLarga = lineas;
                }
            }
        }
    }

    // 5.toString
    @Override
    public String toString() {
        return lineas + " líneas (" + vacias + " vacías), " + palabras + " palabras, " + caracteres
                + " caracteres. La más larga es la " + lineaMasLarga + " (" + longitudMaxima + " caracteres)";
    }
}
