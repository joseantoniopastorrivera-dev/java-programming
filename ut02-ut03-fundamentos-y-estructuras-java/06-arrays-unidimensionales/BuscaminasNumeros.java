//Autor: JAPR
//Fecha: 06/Dic/2026
//Escribe un programa que, dado un tablero de buscaminas con '*' para las minas y '.' para las casillas libres,
//ponga en cada casilla libre el número de minas que la rodean (las 8 vecinas). Si no tiene ninguna, se queda '.'.
//Ejemplo: "*.." / "..." -> "*1." / "11.".

//Nombre de la clase
public class BuscaminasNumeros {

    // MÉTODO QUE RELLENA LOS NÚMEROS
    static String[] numerar(String[] tablero) {
        int filas = tablero.length;
        String[] resultado = new String[filas];
        for (int i = 0; i < filas; i++) {
            StringBuilder fila = new StringBuilder();
            for (int j = 0; j < tablero[i].length(); j++) {
                if (tablero[i].charAt(j) == '*') {
                    fila.append('*');
                    continue;
                }
                // Recorremos el cuadrado 3x3 que rodea la casilla
                int minas = 0;
                for (int di = -1; di <= 1; di++) {
                    for (int dj = -1; dj <= 1; dj++) {
                        int f = i + di;
                        int c = j + dj;
                        // Comprobamos que no nos salimos del tablero antes de leer
                        if (f >= 0 && f < filas && c >= 0 && c < tablero[f].length() && tablero[f].charAt(c) == '*') {
                            minas++;
                        }
                    }
                }
                // (char) ('0' + minas) convierte el número 3 en el carácter '3'
                fila.append(minas == 0 ? '.' : (char) ('0' + minas));
            }
            resultado[i] = fila.toString();
        }
        return resultado;
    }

    // Método main o puerta de entrada
    public static void main(String[] args) {
        int fallos = 0;

        String[] tablero = {
            "*...",
            "..*.",
            "....",
            "*.**"
        };
        String[] esperado = {
            "*211",
            "12*1",
            "1333",
            "*2**"
        };
        String[] r = numerar(tablero);
        System.out.println("---BUSCAMINAS---");
        for (int i = 0; i < r.length; i++) {
            System.out.println(tablero[i] + "   " + r[i]);
            if (!r[i].equals(esperado[i])) fallos++;
        }

        // Un tablero sin minas se queda igual
        String[] vacio = numerar(new String[]{"...", "..."});
        if (!vacio[0].equals("...") || !vacio[1].equals("...")) fallos++;

        // Una casilla rodeada por 8 minas
        String[] lleno = numerar(new String[]{"***", "*.*", "***"});
        if (lleno[1].charAt(1) != '8') fallos++;

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
