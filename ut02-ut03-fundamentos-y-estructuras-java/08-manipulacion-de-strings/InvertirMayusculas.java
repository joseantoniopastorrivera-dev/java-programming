//Autor: JAPR
//Fecha: 15/Dic/2026
//Realiza un programa que cambie las mayúsculas por minúsculas y al revés.
//Por ejemplo, "Hola Mundo" pasa a "hOLA mUNDO".

//Nombre de la clase
public class InvertirMayusculas {

    // Método que invierte mayúsculas y minúsculas
    static String invertir(String texto) {
        StringBuilder sb = new StringBuilder();
        for (char c : texto.toCharArray()) {
            if (Character.isUpperCase(c)) sb.append(Character.toLowerCase(c));
            else if (Character.isLowerCase(c)) sb.append(Character.toUpperCase(c));
            else sb.append(c); // Lo que no es letra se queda igual
        }
        return sb.toString();
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Declaramos los casos de prueba y lo que esperamos
        String[] casos = {"Hola Mundo", "123", "", "jAVA"};
        String[] esperado = {"hOLA mUNDO", "123", "", "Java"};
        int fallos = 0;

        // Recorremos los casos y comparamos
        System.out.println("---INVERTIR MAYÚSCULAS---");
        for (int i = 0; i < casos.length; i++) {
            String r = invertir(casos[i]);
            System.out.println("\"" + casos[i] + "\" -> \"" + r + "\"");
            if (!r.equals(esperado[i])) fallos++;
        }

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
