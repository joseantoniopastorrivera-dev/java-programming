//Autor: JAPR
//Fecha: 29/Nov/2026
//Clase Usuario.java
//Usuario ya validado: nombre, correo y edad. De la contraseña solo se guarda la longitud.

//Carpeta a la que pertenece
package registro_usuarios;

//Nombre de la clase
public class Usuario {

    // 1.Atributos
    private final String nombre;
    private final String correo;
    private final int edad;
    private final int longitudContrasena; // Solo guardamos la longitud: el texto no se conserva

    // 2.Constructor
    // Sin public: solo el validador del mismo paquete puede crear usuarios, así siempre están validados
    Usuario(String nombre, String correo, int edad, int longitudContrasena) {
        this.nombre = nombre;
        this.correo = correo;
        this.edad = edad;
        this.longitudContrasena = longitudContrasena;
    }

    // 3.Getters
    public String getNombre() { return nombre; }
    public String getCorreo() { return correo; }
    public int getEdad() { return edad; }

    // 4.toString
    @Override
    public String toString() {
        // Mostramos la contraseña con asteriscos, nunca en claro
        StringBuilder oculta = new StringBuilder();
        for (int i = 0; i < longitudContrasena; i++) {
            oculta.append('*');
        }
        return nombre + " <" + correo + ">, " + edad + " años, contraseña " + oculta;
    }
}
