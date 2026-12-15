//Autor: JAPR
//Fecha: 15/Dic/2026
//Realiza un programa que cambie todas las apariciones de un carácter por otro recorriendo el texto,
//y compruebe que da lo mismo que String.replace.

//Nombre de la clase
public class SustituirCaracter {

    // Método que sustituye el carácter
    static String sustituir(String s, char viejo, char nuevo) {
        char[] letras = s.toCharArray(); // Pasamos a array porque un String no se puede modificar
        for (int i = 0; i < letras.length; i++) {
            if (letras[i] == viejo) letras[i] = nuevo;
        }
        return new String(letras);
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Declaramos los casos de prueba y lo que esperamos
        String[] casos = {"banana", "hola", ""};
        char[] viejos = {'a', 'z', 'a'};
        char[] nuevos = {'o', 'x', 'b'};
        String[] esperado = {"bonono", "hola", ""};
        int fallos = 0;

        // Recorremos los casos y comparamos
        System.out.println("---SUSTITUIR CARÁCTER---");
        for (int i = 0; i < casos.length; i++) {
            String r = sustituir(casos[i], viejos[i], nuevos[i]);
            System.out.println("\"" + casos[i] + "\" " + viejos[i] + "->" + nuevos[i] + " -> \"" + r + "\"");
            if (!r.equals(esperado[i])) fallos++;
            if (!r.equals(casos[i].replace(viejos[i], nuevos[i]))) fallos++;
        }

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
