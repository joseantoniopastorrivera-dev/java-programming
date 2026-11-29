//Autor: JAPR
//Fecha: 29/Nov/2026
//Programa PruebaRegistro.java

package registro_usuarios;

public class PruebaRegistro {

    private static void intentar(String nombre, String correo, String edad, String contrasena) {
        try {
            Usuario u = ValidadorRegistro.crear(nombre, correo, edad, contrasena);
            System.out.println("Alta correcta: " + u);
        } catch (RegistroInvalidoException e) {
            System.out.println("Alta rechazada (" + nombre + "): " + e.getMessage());
            // También se puede recorrer la lista de errores para, por ejemplo, marcar cada campo en rojo
            StringBuilder campos = new StringBuilder();
            for (CampoInvalidoException c : e.getErrores()) {
                campos.append(c.getCampo()).append(' ');
            }
            System.out.println("  Campos a corregir: " + campos.toString().trim());
        }
        System.out.println();
    }

    public static void main(String[] args) {
        // Datos inventados para las pruebas
        intentar("japr_dam", "JAPR@Ejemplo.com", "21", "Segura2026");   // Todo bien
        intentar("ab", "japr@ejemplo.com", "21", "Segura2026");         // Un error
        intentar("ana", "ana@", "quince", "corta");                     // Tres errores
        intentar("luis!", "luis@ejemplo", "12", "sinnumeros");          // Cuatro errores
        intentar("marta", "marta@ejemplo.es", " 30 ", "SINMINUSCULA1"); // Edad con espacios: vale
    }
}
