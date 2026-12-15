//Autor: JAPR
//Fecha: 15/Dic/2026
//Realiza un programa que saque la extensión de un nombre de fichero: lo que va después del último punto.
//Si no hay punto, o el único está al principio (como en ".gitignore"), no tiene extensión.

//Nombre de la clase
public class ExtensionFichero {

    // Método que saca la extensión
    static String extension(String nombre) {
        int punto = nombre.lastIndexOf('.'); // El último punto, por si hay varios como en .tar.gz
        if (punto <= 0) return "";
        return nombre.substring(punto + 1);
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Declaramos los casos de prueba y lo que esperamos
        String[] casos = {"foto.jpg", "archivo.tar.gz", "README", ".gitignore"};
        String[] esperado = {"jpg", "gz", "", ""};
        int fallos = 0;

        // Recorremos los casos y comparamos
        System.out.println("---EXTENSIÓN DEL FICHERO---");
        for (int i = 0; i < casos.length; i++) {
            String r = extension(casos[i]);
            System.out.println(casos[i] + " -> \"" + r + "\"");
            if (!r.equals(esperado[i])) fallos++;
        }

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
