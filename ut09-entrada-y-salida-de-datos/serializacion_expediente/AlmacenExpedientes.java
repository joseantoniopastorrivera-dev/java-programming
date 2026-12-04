//Autor: JAPR
//Fecha: 29/Nov/2026
//Clase AlmacenExpedientes.java
//Guarda un expediente entero en un fichero de objetos y lo vuelve a cargar, controlando los ficheros que no valen.

//Carpeta a la que pertenece
package serializacion_expediente;

//Importamos las clases que necesitamos
import java.io.EOFException;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.StreamCorruptedException;
import java.nio.file.Files;
import java.nio.file.Path;

//Nombre de la clase
public final class AlmacenExpedientes {

    // 1.Constructor
    private AlmacenExpedientes() { } // Lo hacemos privado porque solo tiene métodos static

    // 2.Métodos
    // MÉTODO PARA GUARDAR
    public static void guardar(Expediente e, Path fichero) throws IOException {
        // ObjectOutputStream envuelve el flujo de bytes del fichero y sabe convertir objetos en bytes
        try (ObjectOutputStream out = new ObjectOutputStream(Files.newOutputStream(fichero))) {
            out.writeObject(e); // Guarda el expediente y, por dentro, toda su lista de alumnos
        }
    }

    // MÉTODO PARA CARGAR
    public static Expediente cargar(Path fichero) throws IOException {
        try (ObjectInputStream in = new ObjectInputStream(Files.newInputStream(fichero))) {
            Object leido = in.readObject();   // readObject devuelve Object: hay que comprobar el tipo
            if (!(leido instanceof Expediente)) {
                throw new IOException("El fichero no contiene un Expediente");
            }
            return (Expediente) leido;
        } catch (StreamCorruptedException e) { // La cabecera no es la de un fichero de objetos
            throw new IOException("El fichero no es un fichero de objetos de Java", e);
        } catch (EOFException e) {             // El fichero está vacío o se cortó antes de acabar el objeto
            throw new IOException("El fichero está vacío o incompleto", e);
        } catch (ClassNotFoundException e) {   // La clase guardada no existe en este programa
            throw new IOException("Clase desconocida en el fichero: " + e.getMessage(), e);
        }
    }
}
