//Autor: JAPR
//Fecha: 29/Nov/2026
//Clase PruebaRegistro.java
//Prueba el registro con datos correctos y con varios errores a la vez, mostrando qué campos hay que corregir.

//Carpeta a la que pertenece
package registro_usuarios;

//Nombre de la clase
public class PruebaRegistro {

    // Método que intenta dar de alta un usuario y muestra el resultado
    private static void intentar(String nombre, String correo, String edad, String contrasena) {
        try {
            Usuario u = ValidadorRegistro.crear(nombre, correo, edad, contrasena);
            System.out.println("Alta correcta: " + u);
        } catch (RegistroInvalidoException e) {
            System.out.println("Alta rechazada (" + nombre + "): " + e.getMessage());
            // También podemos recorrer la lista de errores para, por ejemplo, marcar cada campo en rojo
            StringBuilder campos = new StringBuilder();
            for (CampoInvalidoException c : e.getErrores()) {
                campos.append(c.getCampo()).append(' ');
            }
            System.out.println("  Campos a corregir: " + campos.toString().trim());
        }
        System.out.println();
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Probamos con datos inventados
        intentar("japr_dam", "JAPR@Ejemplo.com", "21", "Segura2026");   // Todo bien
        intentar("ab", "japr@ejemplo.com", "21", "Segura2026");         // Un error
        intentar("ana", "ana@", "quince", "corta");                     // Tres errores
        intentar("luis!", "luis@ejemplo", "12", "sinnumeros");          // Cuatro errores
        intentar("marta", "marta@ejemplo.es", " 30 ", "SINMINUSCULA1"); // Edad con espacios: vale
    }
}
