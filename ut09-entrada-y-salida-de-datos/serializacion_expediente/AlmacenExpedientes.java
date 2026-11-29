//Autor: JAPR
//Fecha: 29/Nov/2026
//Clase AlmacenExpedientes.java: guardar y cargar objetos

package serializacion_expediente;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.StreamCorruptedException;
import java.nio.file.Files;
import java.nio.file.Path;

public final class AlmacenExpedientes {

    private AlmacenExpedientes() { }

    public static void guardar(Expediente e, Path fichero) throws IOException {
        // ObjectOutputStream envuelve el flujo de bytes del fichero y sabe convertir objetos en bytes
        try (ObjectOutputStream out = new ObjectOutputStream(Files.newOutputStream(fichero))) {
            out.writeObject(e); // Guarda el expediente y, por dentro, toda su lista de alumnos
        }
    }

    public static Expediente cargar(Path fichero) throws IOException {
        try (ObjectInputStream in = new ObjectInputStream(Files.newInputStream(fichero))) {
            Object leido = in.readObject();   // readObject devuelve Object: hay que comprobar el tipo
            if (!(leido instanceof Expediente)) {
                throw new IOException("El fichero no contiene un Expediente");
            }
            return (Expediente) leido;
        } catch (StreamCorruptedException e) { // La cabecera no es la de un fichero de objetos
            throw new IOException("El fichero no es un fichero de objetos de Java", e);
        } catch (ClassNotFoundException e) {   // La clase guardada no existe en este programa
            throw new IOException("Clase desconocida en el fichero: " + e.getMessage(), e);
        }
    }
}
