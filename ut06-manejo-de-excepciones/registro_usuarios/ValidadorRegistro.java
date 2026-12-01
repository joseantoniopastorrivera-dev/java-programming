//Autor: JAPR
//Fecha: 29/Nov/2026
//Clase ValidadorRegistro.java
//Valida todos los campos del registro a la vez y, si hay fallos, los lanza juntos en una RegistroInvalidoException.

//Carpeta a la que pertenece
package registro_usuarios;

//Importamos las clases que necesitamos
import java.util.ArrayList;
import java.util.List;

//Nombre de la clase
public final class ValidadorRegistro {

    // 1.Constructor
    private ValidadorRegistro() { } // Lo hacemos privado porque solo tiene métodos static

    // 2.Métodos
    // MÉTODO PARA CREAR EL USUARIO
    public static Usuario crear(String nombre, String correo, String edadTexto, String contrasena)
            throws RegistroInvalidoException {
        // Declaramos la lista de errores y la edad
        List<CampoInvalidoException> errores = new ArrayList<>();
        int edad = 0;

        // Cada campo va en su propio try: así un error no impide revisar los siguientes
        try {
            validarNombre(nombre);
        } catch (CampoInvalidoException e) {
            errores.add(e);
        }
        try {
            validarCorreo(correo);
        } catch (CampoInvalidoException e) {
            errores.add(e);
        }
        try {
            edad = validarEdad(edadTexto);
        } catch (CampoInvalidoException e) {
            errores.add(e);
        }
        try {
            validarContrasena(contrasena);
        } catch (CampoInvalidoException e) {
            errores.add(e);
        }

        // Si hay algún error, lanzamos una sola excepción con todos los fallos
        if (!errores.isEmpty()) {
            throw new RegistroInvalidoException(errores);
        }
        return new Usuario(nombre, correo.toLowerCase(), edad, contrasena.length());
    }

    // Validamos el nombre de usuario
    private static void validarNombre(String nombre) throws CampoInvalidoException {
        // \\w = letra, número o _. {3,15}: entre 3 y 15
        if (nombre == null || !nombre.matches("\\w{3,15}")) {
            throw new CampoInvalidoException("usuario", "de 3 a 15 letras, números o _");
        }
    }

    // Validamos el correo
    private static void validarCorreo(String correo) throws CampoInvalidoException {
        // Es sencilla a propósito: algo@algo.algo sin espacios. Validar correos "de verdad" es mucho más complejo
        if (correo == null || !correo.matches("[^@\\s]+@[^@\\s]+\\.[a-zA-Z]{2,}")) {
            throw new CampoInvalidoException("correo", "formato no válido");
        }
    }

    // Validamos la edad y la devolvemos ya convertida
    private static int validarEdad(String texto) throws CampoInvalidoException {
        int edad;
        try {
            edad = Integer.parseInt(texto.trim());
        } catch (NumberFormatException | NullPointerException e) { // Texto no numérico o null
            throw new CampoInvalidoException("edad", "no es un número entero");
        }
        if (edad < 16 || edad > 120) {
            throw new CampoInvalidoException("edad", "tiene que estar entre 16 y 120");
        }
        return edad;
    }

    // Validamos la contraseña
    private static void validarContrasena(String c) throws CampoInvalidoException {
        if (c == null || c.length() < 8) {
            throw new CampoInvalidoException("contraseña", "al menos 8 caracteres");
        }
        // .*[A-Z].*: contiene al menos una mayúscula en cualquier posición
        if (!c.matches(".*[A-Z].*") || !c.matches(".*[a-z].*") || !c.matches(".*\\d.*")) {
            throw new CampoInvalidoException("contraseña", "necesita mayúscula, minúscula y número");
        }
    }
}
