//Autor: JAPR
//Fecha: 15/Dic/2026
//Realiza un programa que pase un número decimal a binario dividiendo entre 2 y guardando los restos,
//y compruebe que da lo mismo que Integer.toBinaryString.

//Nombre de la clase
public class DecimalABinario {

    // Método que pasa de decimal a binario
    static String aBinario(int n) {
        if (n == 0) return "0";
        String r = "";
        while (n > 0) {
            r = (n % 2) + r; // Añadimos el resto delante porque los restos salen al revés
            n /= 2;
        }
        return r;
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Declaramos los casos de prueba y lo que esperamos
        int[] casos = {0, 5, 255, 32};
        String[] esperado = {"0", "101", "11111111", "100000"};
        int fallos = 0;

        // Recorremos los casos y comparamos
        System.out.println("---DECIMAL A BINARIO---");
        for (int i = 0; i < casos.length; i++) {
            String r = aBinario(casos[i]);
            System.out.println(casos[i] + " -> " + r);
            if (!r.equals(esperado[i]) || !r.equals(Integer.toBinaryString(casos[i]))) fallos++;
        }

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
