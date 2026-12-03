//Autor: JAPR
//Fecha: 03/Dic/2026
//Clase PruebaInforme.java
//Crea un CSV temporal con alguna línea errónea, genera el informe y lo muestra.

//Carpeta a la que pertenece
package notas_csv;

//Importamos las clases que necesitamos
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.List;

//Nombre de la clase
public class PruebaInforme {

    // Método main o puerta de entrada
    public static void main(String[] args) throws IOException {

        // Creamos el CSV temporal
        Path csv = Files.createTempFile("notas", ".csv");
        Path salida = Files.createTempFile("informe", ".txt");
        Files.write(csv, Arrays.asList(
                "alumno;examen1;examen2;practicas",
                "Ana;8,5;9;10",
                "Luis;4;5,5;6",
                "Eva;siete;8;9",
                "Hugo;3;2,5",
                "Zoe;6;6;12",
                "Iker;5;4;7"), StandardCharsets.UTF_8);

        // Leemos y escribimos el informe
        InformeNotas informe = new InformeNotas();
        informe.leer(csv);
        informe.escribir(salida);

        // Mostramos el informe y los errores
        System.out.println("---INFORME GENERADO---");
        List<String> lineas = Files.readAllLines(salida, StandardCharsets.UTF_8);
        for (String l : lineas) {
            System.out.println(l);
        }
        System.out.println("\n--LÍNEAS CON ERRORES--");
        for (String e : informe.getErrores()) {
            System.out.println(e);
        }

        // Borramos los temporales
        Files.delete(csv);
        Files.delete(salida);

        // Veredicto final: 3 alumnos válidos, 3 errores y Ana la primera con 9,1x
        boolean ok = informe.getAlumnos() == 3 && informe.getErrores().size() == 3
                && lineas.get(1).startsWith("Ana") && lineas.get(1).contains("9.1");
        System.out.println(ok ? "\nTodas las pruebas correctas" : "\nHay fallos");
    }
}
