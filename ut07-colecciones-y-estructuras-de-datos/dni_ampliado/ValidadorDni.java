//Autor: JAPR
//Fecha: 28/Nov/2026
//Clase ValidadorDni.java
//Clase de utilidad que calcula la letra de un DNI y lo valida, devolviéndolo normalizado.

//Carpeta a la que pertenece
package dni_ampliado;

//Nombre de la clase
// final + constructor privado: es una clase de utilidad, solo tiene métodos static (como Math)
public final class ValidadorDni {

    // 1.Atributos
    // Tabla oficial: la posición i es la letra que corresponde al resto i
    private static final String LETRAS = "TRWAGMYFPDXBNJZSQVHLCKE";

    // 2.Constructor
    private ValidadorDni() { } // Así nadie puede hacer new ValidadorDni()

    // 3.Métodos
    // Calculamos la letra de control de un número de DNI
    public static char calcularLetra(int numero) {
        return LETRAS.charAt(numero % 23); // % da el resto (0..22): justo los índices de la tabla
    }

    // MÉTODO PARA VALIDAR
    // Validamos y devolvemos el DNI normalizado (sin espacios y en mayúsculas)
    public static String validar(String dni) throws DniInvalidoException {
        if (dni == null) { // Lo comprobamos antes de llamar a ningún método sobre dni
            throw new DniInvalidoException("null", "está vacío");
        }
        String limpio = dni.trim().toUpperCase(); // trim quita espacios al principio y al final
        // Expresión regular: \\d{8} = 8 dígitos, [A-Z] = una letra. matches() exige que encaje entero
        if (!limpio.matches("\\d{8}[A-Z]")) {
            throw new DniInvalidoException(dni, "debe tener 8 cifras y una letra");
        }
        // substring(0, 8) coge los 8 primeros caracteres y parseInt los convierte en número
        int numero = Integer.parseInt(limpio.substring(0, 8));
        char letra = limpio.charAt(8); // Posición 8: la novena, la letra
        char correcta = calcularLetra(numero);
        if (letra != correcta) { // Los char se comparan con != (es un tipo primitivo)
            throw new DniInvalidoException(dni, "la letra debería ser " + correcta);
        }
        return limpio;
    }
}
