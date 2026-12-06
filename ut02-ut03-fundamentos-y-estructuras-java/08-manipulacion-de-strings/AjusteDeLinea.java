//Autor: JAPR
//Fecha: 06/Dic/2026
//Escribe un programa que reparta un texto en líneas de como mucho n caracteres sin partir palabras.
//Una palabra más larga que n va sola en su línea. Las líneas se separan con "\n".
//Ejemplo con n = 10: "el perro come pienso" -> "el perro\ncome\npienso".

//Nombre de la clase
public class AjusteDeLinea {

    // MÉTODO QUE AJUSTA EL TEXTO AL ANCHO
    static String ajustar(String texto, int ancho) {
        String limpio = texto.trim();
        if (limpio.isEmpty()) {
            return "";
        }
        String[] palabras = limpio.split("\\s+");
        StringBuilder resultado = new StringBuilder();
        StringBuilder linea = new StringBuilder();
        for (String p : palabras) {
            // Si la línea ya tiene algo y la palabra no cabe (contando el espacio), cerramos la línea
            if (linea.length() > 0 && linea.length() + 1 + p.length() > ancho) {
                resultado.append(linea).append('\n');
                linea.setLength(0); // Vaciamos el StringBuilder para empezar la línea siguiente
            }
            if (linea.length() > 0) {
                linea.append(' ');
            }
            linea.append(p);
        }
        resultado.append(linea); // La última línea no lleva salto detrás
        return resultado.toString();
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Declaramos los casos de prueba y lo que debería salir
        String[] textos = {"el perro come pienso", "uno dos tres", "supercalifragilístico sí", "  ", "hola"};
        int[] anchos = {10, 7, 5, 10, 4};
        String[] esperado = {"el perro\ncome\npienso", "uno dos\ntres", "supercalifragilístico\nsí", "", "hola"};
        int fallos = 0;

        System.out.println("---AJUSTE DE LÍNEA---");
        for (int i = 0; i < textos.length; i++) {
            String r = ajustar(textos[i], anchos[i]);
            System.out.println("Ancho " + anchos[i] + ":\n" + r + "\n--");
            if (!r.equals(esperado[i])) fallos++;
        }

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
