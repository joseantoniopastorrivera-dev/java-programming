//Autor: JAPR
//Fecha: 29/Nov/2026
//Entidad Usuario.java

package registro_usuarios;

public class Usuario {
    private final String nombre;
    private final String correo;
    private final int edad;
    private final int longitudContrasena; // Solo se guarda la longitud: el texto no se conserva

    // Sin public: solo el validador del mismo paquete puede crear usuarios, así siempre están validados
    Usuario(String nombre, String correo, int edad, int longitudContrasena) {
        this.nombre = nombre;
        this.correo = correo;
        this.edad = edad;
        this.longitudContrasena = longitudContrasena;
    }

    public String getNombre() { return nombre; }
    public String getCorreo() { return correo; }
    public int getEdad() { return edad; }

    @Override
    public String toString() {
        // La contraseña se muestra con asteriscos, nunca en claro
        StringBuilder oculta = new StringBuilder();
        for (int i = 0; i < longitudContrasena; i++) {
            oculta.append('*');
        }
        return nombre + " <" + correo + ">, " + edad + " años, contraseña " + oculta;
    }
}
