//Autor: JAPR
//Fecha: 06/Dic/2026
//Clase SalaCine.java
//Sala de cine con una matriz de butacas: reserva sueltas o en grupo (todo o nada) y lanza excepciones si no se puede.

//Carpeta a la que pertenece
package reserva_butacas;

//Nombre de la clase
public class SalaCine {

    // 1.Atributos
    private final boolean[][] ocupadas; // true = reservada

    // 2.Constructor
    public SalaCine(int filas, int asientosPorFila) {
        if (filas <= 0 || asientosPorFila <= 0) {
            throw new IllegalArgumentException("La sala necesita filas y asientos");
        }
        ocupadas = new boolean[filas][asientosPorFila]; // Todo empieza a false: libre
    }

    // 3.Métodos
    // Comprueba que la posición existe (error de programación: excepción no comprobada)
    private void comprobarPosicion(int fila, int asiento) {
        if (fila < 0 || fila >= ocupadas.length || asiento < 0 || asiento >= ocupadas[fila].length) {
            throw new IndexOutOfBoundsException("No existe la butaca " + (fila + 1) + "-" + (asiento + 1));
        }
    }

    // Reserva una butaca. Las filas y asientos se cuentan desde 0
    public void reservar(int fila, int asiento) throws ButacaOcupadaException {
        comprobarPosicion(fila, asiento);
        if (ocupadas[fila][asiento]) {
            throw new ButacaOcupadaException(fila, asiento); // Situación esperable: excepción comprobada
        }
        ocupadas[fila][asiento] = true;
    }

    // Reserva n butacas seguidas: o todas o ninguna
    public void reservarGrupo(int fila, int desde, int n) throws ButacaOcupadaException {
        if (n <= 0) {
            throw new IllegalArgumentException("El grupo tiene que ser de al menos 1");
        }
        // Comprobamos el principio y el final antes de sumar: desde + n podría desbordar el int
        // y, al quedar negativo, los bucles no darían ni una vuelta y la reserva "saldría bien" sin reservar nada
        comprobarPosicion(fila, desde);
        if (n > ocupadas[fila].length - desde) {
            throw new IndexOutOfBoundsException("El grupo se sale de la fila " + (fila + 1));
        }
        // 1º comprobamos TODAS sin tocar nada; así, si una falla, la sala queda como estaba
        for (int a = desde; a < desde + n; a++) {
            comprobarPosicion(fila, a);
            if (ocupadas[fila][a]) {
                throw new ButacaOcupadaException(fila, a);
            }
        }
        // 2º si todas estaban libres, las reservamos
        for (int a = desde; a < desde + n; a++) {
            ocupadas[fila][a] = true;
        }
    }

    // Anula una reserva; devuelve false si la butaca no estaba reservada
    public boolean cancelar(int fila, int asiento) {
        comprobarPosicion(fila, asiento);
        boolean estaba = ocupadas[fila][asiento];
        ocupadas[fila][asiento] = false;
        return estaba;
    }

    public int libres() {
        int n = 0;
        for (boolean[] fila : ocupadas) {
            for (boolean b : fila) {
                if (!b) n++;
            }
        }
        return n;
    }

    // 4.toString: dibujo de la sala ("O" libre, "X" ocupada)
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (int f = 0; f < ocupadas.length; f++) {
            sb.append(String.format("Fila %2d: ", f + 1));
            for (boolean b : ocupadas[f]) {
                sb.append(b ? 'X' : 'O');
            }
            sb.append('\n');
        }
        return sb.toString();
    }
}
