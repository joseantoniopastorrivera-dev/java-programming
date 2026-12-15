//Autor: JAPR
//Fecha: 15/Dic/2026
//Realiza un programa que compruebe si un email tiene una forma básica válida: una sola @ que no esté
//al principio, y después un punto que no vaya justo tras la @ ni al final.

//Nombre de la clase
public class ValidarEmail {

    // Método que valida el email
    static boolean esValido(String email) {
        int arroba = email.indexOf('@');
        if (arroba <= 0 || arroba != email.lastIndexOf('@')) return false; // Si indexOf y lastIndexOf difieren, hay más de una
        int punto = email.lastIndexOf('.');
        return punto > arroba + 1 && punto < email.length() - 1;
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Declaramos los casos de prueba y lo que esperamos
        String[] casos = {"ana@correo.es", "ana@correo", "@correo.es", "ana@@correo.es", "ana@.es", "ana@correo."};
        boolean[] esperado = {true, false, false, false, false, false};
        int fallos = 0;

        // Recorremos los casos y comparamos
        System.out.println("---VALIDAR EMAIL---");
        for (int i = 0; i < casos.length; i++) {
            boolean r = esValido(casos[i]);
            System.out.println(casos[i] + " -> " + r);
            if (r != esperado[i]) fallos++;
        }

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
