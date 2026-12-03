//Autor: JAPR
//Fecha: 03/Dic/2026
//Realiza un programa que pida contraseñas hasta que se introduzca una segura. Una contraseña es segura si:
//tiene al menos 8 caracteres, una mayúscula, una minúscula, un dígito, un símbolo (no letra ni dígito)
//y ningún espacio. Por cada intento muestra qué reglas no cumple.
//Ejemplo: "hola" -> le faltan longitud, mayúscula, dígito y símbolo.

//Importamos el scanner
import java.util.Scanner;

//Nombre de la clase
public class ValidadorContrasena {

    // MÉTODO QUE DEVUELVE LOS FALLOS (cadena vacía si es segura)
    static String fallos(String c) {
        // Declaramos los contadores de cada tipo de carácter
        boolean mayus = false, minus = false, digito = false, simbolo = false, espacio = false;
        // Recorremos la contraseña y clasificamos cada carácter
        for (int i = 0; i < c.length(); i++) {
            char ch = c.charAt(i);
            if (Character.isUpperCase(ch)) {
                mayus = true;
            } else if (Character.isLowerCase(ch)) {
                minus = true;
            } else if (Character.isDigit(ch)) {
                digito = true;
            } else if (Character.isWhitespace(ch)) {
                espacio = true;
            } else {
                simbolo = true; // Todo lo que no es letra, dígito ni espacio es un símbolo
            }
        }
        // Juntamos las reglas que no se cumplen
        String r = "";
        if (c.length() < 8) r += "longitud mínima de 8; ";
        if (!mayus) r += "falta una mayúscula; ";
        if (!minus) r += "falta una minúscula; ";
        if (!digito) r += "falta un dígito; ";
        if (!simbolo) r += "falta un símbolo; ";
        if (espacio) r += "no puede tener espacios; ";
        return r;
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Activamos el scanner
        Scanner scanner = new Scanner(System.in);

        // Pedimos contraseñas hasta que una sea segura
        String errores;
        int intentos = 0;
        do {
            System.out.print("Introduce una contraseña: ");
            if (!scanner.hasNextLine()) {
                System.out.println("\nNo hay más datos de entrada.");
                break; // Salimos si se acaba la entrada (por ejemplo, al pasarle un fichero)
            }
            String c = scanner.nextLine();
            intentos++;
            errores = fallos(c);
            if (errores.isEmpty()) {
                System.out.println("Contraseña segura tras " + intentos + " intento(s).");
            } else {
                System.out.println("No es segura: " + errores);
            }
        } while (!errores.isEmpty());

        // Apagamos el scanner para liberar memoria
        scanner.close();
    }
}
