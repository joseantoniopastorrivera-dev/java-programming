//Autor: JAPR
//Fecha: 06/Dic/2026
//Clase Parking.java
//Parking con un array de plazas: aparca en la primera libre, cobra por minutos al salir y lleva la caja.

//Carpeta a la que pertenece
package parking;

//Nombre de la clase
public class Parking {

    // 1.Atributos
    public static final double PRECIO_MINUTO = 0.05;
    public static final double MAXIMO_DIARIO = 20.0; // Tope que se cobra por estancia
    private final Plaza[] plazas;
    private double caja;

    // 2.Constructor
    public Parking(int numPlazas) {
        if (numPlazas <= 0) {
            throw new IllegalArgumentException("El parking necesita al menos una plaza");
        }
        plazas = new Plaza[numPlazas];
        // El array de objetos nace lleno de null: hay que crear cada plaza
        for (int i = 0; i < numPlazas; i++) {
            plazas[i] = new Plaza(i + 1);
        }
    }

    // 3.Métodos
    // Busca la plaza donde está una matrícula (null si no está)
    private Plaza buscar(String matricula) {
        for (Plaza p : plazas) {
            // matricula.equals(...) y no ==: los String se comparan por contenido
            if (!p.estaLibre() && p.getMatricula().equals(matricula)) {
                return p;
            }
        }
        return null;
    }

    // Aparca en la primera plaza libre y devuelve su número (-1 si está lleno o ya estaba dentro)
    public int entrar(String matricula, int minuto) {
        if (matricula == null || matricula.trim().isEmpty() || buscar(matricula) != null) {
            return -1;
        }
        for (Plaza p : plazas) {
            if (p.estaLibre()) {
                p.ocupar(matricula, minuto);
                return p.getNumero();
            }
        }
        return -1; // No quedan plazas
    }

    // Saca el coche, cobra y devuelve el importe (-1 si no estaba dentro)
    public double salir(String matricula, int minuto) {
        Plaza p = buscar(matricula);
        if (p == null) {
            return -1;
        }
        // Salir antes de entrar daría minutos negativos y un cobro negativo que restaría de la caja
        if (minuto < p.getMinutoEntrada()) {
            throw new IllegalArgumentException("La salida (" + minuto + ") es anterior a la entrada (" + p.getMinutoEntrada() + ")");
        }
        int minutos = p.liberar(minuto);
        double importe = Math.min(minutos * PRECIO_MINUTO, MAXIMO_DIARIO);
        caja += importe;
        return importe;
    }

    public int plazasLibres() {
        int libres = 0;
        for (Plaza p : plazas) {
            if (p.estaLibre()) libres++;
        }
        return libres;
    }

    // 4.Getters
    public double getCaja() {
        return caja;
    }

    // 5.toString: una línea por plaza
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (Plaza p : plazas) {
            sb.append(p).append('\n');
        }
        return sb.toString();
    }
}
