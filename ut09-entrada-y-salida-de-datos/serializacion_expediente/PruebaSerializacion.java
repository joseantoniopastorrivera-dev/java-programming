//Autor: JAPR
//Fecha: 29/Nov/2026
//Clase PruebaSerializacion.java
//Guarda un expediente, lo carga, comprueba que la caché transient no viaja y prueba un fichero que no es de objetos.

//Carpeta a la que pertenece
package serializacion_expediente;

//Importamos las clases que necesitamos
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Collections;

//Nombre de la clase
public class PruebaSerializacion {

    // Método main o puerta de entrada
    public static void main(String[] args) throws IOException {

        // Creamos el expediente con dos alumnos
        Expediente exp = new Expediente("IES de ejemplo");
        Alumno a1 = new Alumno("Ana", "1º DAM");
        a1.ponerNota("Programación", 8.5);
        a1.ponerNota("Bases de datos", 7);
        Alumno a2 = new Alumno("Luis", "1º DAM");
        a2.ponerNota("Programación", 9.25);
        a2.ponerNota("Bases de datos", 8.75);
        exp.matricular(a1);
        exp.matricular(a2);
        System.out.println("Antes de guardar, ¿Ana tiene la media en caché? " + a1.tieneMediaEnCache()); // false
        System.out.printf("Media del grupo: %.2f%n", exp.mediaDelGrupo()); // Calcula y guarda las medias
        System.out.println("Ahora, ¿Ana tiene la media en caché? " + a1.tieneMediaEnCache());           // true

        // Guardamos en un fichero temporal
        Path f = Files.createTempFile("expediente", ".dat");
        AlmacenExpedientes.guardar(exp, f);
        System.out.println("\nGuardado: " + Files.size(f) + " bytes");

        // Lo volvemos a cargar
        Expediente leido = AlmacenExpedientes.cargar(f);
        System.out.println("Cargado: " + leido.getCentro() + ", " + leido.getAlumnos().size() + " alumnos");
        System.out.println("¿Es el mismo objeto? " + (leido == exp) + " (es una copia nueva)");

        // Comprobamos que la caché no ha viajado y que las notas son las mismas
        Alumno ana = leido.getAlumnos().get(0);
        System.out.println("¿La caché de Ana viajó en el fichero? " + ana.tieneMediaEnCache()); // false: era transient
        for (Alumno a : leido.getAlumnos()) {
            System.out.println("  " + a); // toString llama a media(): se recalcula
        }
        System.out.println("Mejor alumno: " + leido.mejorAlumno().getNombre());
        System.out.println("¿Notas iguales? " + ana.getNotas().equals(a1.getNotas()));

        // Probamos a cargar un fichero de texto normal
        System.out.println("\n--- Fichero que no es de objetos ---");
        Path texto = Files.createTempFile("no-objeto", ".txt");
        Files.write(texto, Collections.singletonList("esto es texto normal"), StandardCharsets.UTF_8);
        try {
            AlmacenExpedientes.cargar(texto);
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage() + " (causa: " + e.getCause().getClass().getSimpleName() + ")");
        }

        // Borramos los temporales
        Files.deleteIfExists(f);
        Files.deleteIfExists(texto);
    }
}
