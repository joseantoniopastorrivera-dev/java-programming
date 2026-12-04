//Autor: JAPR
//Fecha: 03/Dic/2026
//Clase Conversor.java
//Métodos estáticos que convierten texto en números sin que el programa se detenga por un dato mal escrito.

//Carpeta a la que pertenece
package conversor_seguro;

//Nombre de la clase
public class Conversor {

    // MÉTODO A ENTERO CON VALOR POR DEFECTO
    public static int aEntero(String texto, int porDefecto) {
        if (texto == null) {
            return porDefecto;
        }
        try {
            return Integer.parseInt(texto.trim()); // parseInt lanza NumberFormatException si no es un número
        } catch (NumberFormatException e) {
            return porDefecto; // Tragamos el error a propósito y devolvemos el valor por defecto
        }
    }

    // MÉTODO A DECIMAL QUE ADMITE COMA
    public static double aDecimal(String texto) {
        if (texto == null) {
            // Misma excepción que con un texto no numérico, en vez de NullPointerException
            throw new NumberFormatException("null no es un número decimal");
        }
        try {
            return Double.parseDouble(texto.trim().replace(',', '.'));
        } catch (NumberFormatException e) {
            // Relanzamos la excepción con un mensaje más útil para el usuario
            throw new NumberFormatException("\"" + texto + "\" no es un número decimal");
        }
    }

    // MÉTODO QUE SUMA UNA LÍNEA "3;4,5;x;10" -> devuelve {suma, ignorados}
    public static double[] sumarLinea(String linea) {
        double suma = 0;
        int ignorados = 0;
        for (String trozo : linea.split(";")) {
            try {
                suma += aDecimal(trozo);
            } catch (NumberFormatException e) {
                ignorados++;
            }
        }
        return new double[] {suma, ignorados};
    }
}
