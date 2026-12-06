//Autor: JAPR
//Fecha: 06/Dic/2026
//Escribe un programa que pase nombres de variables de camelCase a snake_case y al revés.
//Ejemplo: "precioConIva" -> "precio_con_iva" y "total_de_la_compra" -> "totalDeLaCompra".
//Una mayúscula al principio no lleva guion delante: "NombreClase" -> "nombre_clase".

//Nombre de la clase
public class CamelCaseASnakeCase {

    // MÉTODO DE camelCase A snake_case
    static String aSnake(String camel) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < camel.length(); i++) {
            char c = camel.charAt(i);
            if (Character.isUpperCase(c)) {
                // Delante de cada mayúscula va un guion bajo, menos si es la primera letra
                if (i > 0) {
                    sb.append('_');
                }
                sb.append(Character.toLowerCase(c));
            } else {
                sb.append(c);
            }
        }
        return sb.toString();
    }

    // MÉTODO DE snake_case A camelCase
    static String aCamel(String snake) {
        StringBuilder sb = new StringBuilder();
        boolean siguienteMayuscula = false; // Se activa al ver un guion bajo
        for (int i = 0; i < snake.length(); i++) {
            char c = snake.charAt(i);
            if (c == '_') {
                // El guion no se copia: solo avisa de que la letra siguiente va en mayúscula
                siguienteMayuscula = sb.length() > 0; // Un guion al principio no pone mayúscula
            } else if (siguienteMayuscula) {
                sb.append(Character.toUpperCase(c));
                siguienteMayuscula = false;
            } else {
                sb.append(c);
            }
        }
        return sb.toString();
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {
        int fallos = 0;

        // Probamos camelCase -> snake_case
        String[] camel = {"precioConIva", "NombreClase", "x", "edadMediaDelGrupo"};
        String[] snakeEsperado = {"precio_con_iva", "nombre_clase", "x", "edad_media_del_grupo"};
        System.out.println("---CAMEL A SNAKE---");
        for (int i = 0; i < camel.length; i++) {
            String r = aSnake(camel[i]);
            System.out.println(camel[i] + " -> " + r);
            if (!r.equals(snakeEsperado[i])) fallos++;
        }

        // Probamos snake_case -> camelCase
        String[] snake = {"total_de_la_compra", "nota", "num__alumnos", "_privado"};
        String[] camelEsperado = {"totalDeLaCompra", "nota", "numAlumnos", "privado"};
        System.out.println("\n---SNAKE A CAMEL---");
        for (int i = 0; i < snake.length; i++) {
            String r = aCamel(snake[i]);
            System.out.println(snake[i] + " -> " + r);
            if (!r.equals(camelEsperado[i])) fallos++;
        }

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
