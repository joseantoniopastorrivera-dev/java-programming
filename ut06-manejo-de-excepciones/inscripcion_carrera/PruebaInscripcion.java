//Autor: JAPR
//Fecha: 03/Dic/2026
//Clase PruebaInscripcion.java
//Prueba las inscripciones y trata cada excepción en su propio catch.

//Carpeta a la que pertenece
package inscripcion_carrera;

//Nombre de la clase
public class PruebaInscripcion {

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Creamos la carrera y los intentos de inscripción
        Carrera carrera = new Carrera("San Silvestre de Alcalá", 16);
        Object[][] intentos = {
            {"Lucía", 20, 7}, {"Pablo", 14, 8}, {"Marta", 30, 7}, {"Hugo", 25, 600}, {"", 40, 9}, {"Sara", 16, 9}
        };
        String esperado = "OK EDAD DORSAL GENERAL NOMBRE OK ";
        String obtenido = "";

        // Intentamos cada inscripción
        System.out.println("---INSCRIPCIONES---");
        for (Object[] i : intentos) {
            String nombre = (String) i[0];
            int edad = (Integer) i[1];
            int dorsal = (Integer) i[2];
            try {
                carrera.inscribir(nombre, edad, dorsal);
                System.out.println("Inscrito " + nombre + " con el dorsal " + dorsal);
                obtenido += "OK ";
            } catch (EdadNoPermitidaException e) {
                // Los catch van del más concreto al más general; al revés, Java da error de compilación
                System.out.println("EDAD: " + e.getMessage() + " (le faltan " + (e.getMinima() - e.getEdad()) + " años)");
                obtenido += "EDAD ";
            } catch (DorsalOcupadoException e) {
                System.out.println("DORSAL: " + e.getMessage());
                obtenido += "DORSAL ";
            } catch (InscripcionException e) {
                System.out.println("GENERAL: " + e.getMessage());
                obtenido += "GENERAL ";
            } catch (IllegalArgumentException e) {
                System.out.println("NOMBRE: " + e.getMessage());
                obtenido += "NOMBRE ";
            } finally {
                // finally se ejecuta siempre, haya error o no
                System.out.println("   (inscritos hasta ahora: " + carrera.getInscritos() + ")");
            }
        }

        // Veredicto final
        System.out.println(obtenido.equals(esperado) && carrera.getInscritos() == 2
                ? "\nTodas las pruebas correctas" : "\nHay fallos: " + obtenido);
    }
}
