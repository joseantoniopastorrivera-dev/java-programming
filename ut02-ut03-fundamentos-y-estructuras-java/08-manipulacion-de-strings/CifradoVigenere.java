//Autor: JAPR
//Fecha: 03/Dic/2026
//Realiza un programa que cifre y descifre un mensaje con el cifrado de Vigenère. Es como el César, pero
//cada letra se desplaza según una letra de la clave, que se repite a lo largo del mensaje (A=0, B=1...).
//Solo se cifran las letras A-Z; los espacios y signos se dejan igual y no gastan letra de la clave.
//Ejemplo con clave "LIMON": "ATACAR AL AMANECER" -> "LBMQNC IX OZLVQQRC".

//Nombre de la clase
public class CifradoVigenere {

    // MÉTODO QUE CIFRA (sentido = 1) O DESCIFRA (sentido = -1)
    static String aplicar(String texto, String clave, int sentido) {
        StringBuilder sb = new StringBuilder();
        String t = texto.toUpperCase();
        String k = clave.toUpperCase();
        // Una clave vacía daría % 0 y una con otros signos, desplazamientos fuera de 0-25
        if (!k.matches("[A-Z]+")) {
            throw new IllegalArgumentException("La clave solo puede tener letras A-Z: \"" + clave + "\"");
        }
        int j = 0; // Posición dentro de la clave
        // Recorremos el mensaje letra a letra
        for (int i = 0; i < t.length(); i++) {
            char c = t.charAt(i);
            if (c < 'A' || c > 'Z') {
                sb.append(c); // No es letra: la copiamos tal cual
                continue;
            }
            // Calculamos el desplazamiento con la letra de la clave que toca
            int desp = k.charAt(j % k.length()) - 'A';
            // Sumamos 26 antes del % para que no salga negativo al descifrar
            int nueva = ((c - 'A') + sentido * desp + 26) % 26;
            sb.append((char) ('A' + nueva));
            j++; // Solo avanzamos en la clave cuando hemos usado una letra
        }
        return sb.toString();
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Declaramos el mensaje y la clave
        String mensaje = "Atacar al amanecer";
        String clave = "LIMON";

        // Ciframos y desciframos
        String cifrado = aplicar(mensaje, clave, 1);
        String descifrado = aplicar(cifrado, clave, -1);
        System.out.println("---CIFRADO DE VIGENÈRE---");
        System.out.println("Mensaje:    " + mensaje);
        System.out.println("Clave:      " + clave);
        System.out.println("Cifrado:    " + cifrado);
        System.out.println("Descifrado: " + descifrado);

        // Veredicto final
        boolean ok = cifrado.equals("LBMQNC IX OZLVQQRC") && descifrado.equals(mensaje.toUpperCase());
        System.out.println(ok ? "Todas las pruebas correctas" : "Hay fallos");
    }
}
