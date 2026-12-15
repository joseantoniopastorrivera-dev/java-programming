//Autor: JAPR
//Fecha: 15/Dic/2026
//Realiza un programa que escriba un texto alternando mayúsculas y minúsculas, letra a letra,
//empezando en mayúscula. Los espacios no cuentan: "hola mundo" pasa a "HoLa MuNdO".

//Nombre de la clase
public class MayusculasAlternas {

    // Método que alterna mayúsculas y minúsculas
    static String alternar(String texto) {
        StringBuilder sb = new StringBuilder();
        int letras = 0; // Contamos solo las letras para que los espacios no rompan la alternancia
        for (char c : texto.toCharArray()) {
            if (Character.isLetter(c)) {
                sb.append(letras % 2 == 0 ? Character.toUpperCase(c) : Character.toLowerCase(c));
                letras++;
            } else {
                sb.append(c);
            }
        }
        return sb.toString();
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Declaramos los casos de prueba y lo que esperamos
        String[] casos = {"hola mundo", "java", "", "ABC def"};
        String[] esperado = {"HoLa MuNdO", "JaVa", "", "AbC dEf"};
        int fallos = 0;

        // Recorremos los casos y comparamos
        System.out.println("---MAYÚSCULAS ALTERNAS---");
        for (int i = 0; i < casos.length; i++) {
            String r = alternar(casos[i]);
            System.out.println("\"" + casos[i] + "\" -> \"" + r + "\"");
            if (!r.equals(esperado[i])) fallos++;
        }

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
