//Autor: JAPR
//Fecha: 15/Dic/2026
//Realiza un programa que cuente las letras mayúsculas y minúsculas de un texto con
//Character.isUpperCase y Character.isLowerCase. Los números y espacios no cuentan.

//Importamos las clases que necesitamos
import java.util.Arrays;

//Nombre de la clase
public class ContarMayusculasMinusculas {

    // Método que cuenta mayúsculas y minúsculas
    static int[] contar(String s) {
        int mayus = 0;
        int minus = 0;
        for (char c : s.toCharArray()) {
            if (Character.isUpperCase(c)) mayus++;
            else if (Character.isLowerCase(c)) minus++; // Los dígitos y espacios no son ni una cosa ni otra
        }
        return new int[] {mayus, minus};
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Declaramos los casos de prueba y lo que esperamos
        String[] casos = {"Hola Mundo", "ABC def 123", ""};
        int[][] esperado = {{2, 7}, {3, 3}, {0, 0}};
        int fallos = 0;

        // Recorremos los casos y comparamos
        System.out.println("---MAYÚSCULAS Y MINÚSCULAS---");
        for (int i = 0; i < casos.length; i++) {
            int[] r = contar(casos[i]);
            System.out.println("\"" + casos[i] + "\" -> " + r[0] + " mayúsculas, " + r[1] + " minúsculas");
            if (!Arrays.equals(r, esperado[i])) fallos++;
        }

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
