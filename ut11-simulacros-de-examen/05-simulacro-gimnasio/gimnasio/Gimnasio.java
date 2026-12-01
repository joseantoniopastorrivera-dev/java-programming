//Autor: JAPR
//Fecha: 01/Dic/2026
//Clase Gimnasio.java

package gimnasio;

import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

public class Gimnasio {
    private static final int EDAD_MINIMA = 16;

    private final Map<Integer, Socio> socios = new HashMap<>();
    private final Map<String, Clase> clases = new TreeMap<>(); // Ordenadas por nombre

    public Socio alta(String nombre, int edad, TipoCuota cuota) throws GimnasioException {
        if (edad < EDAD_MINIMA) {
            throw new GimnasioException(nombre + " no tiene la edad mínima (" + EDAD_MINIMA + ")");
        }
        Socio s = new Socio(nombre, edad, cuota);
        socios.put(s.getNumero(), s);
        return s;
    }

    public void anadirClase(Clase c) {
        clases.put(c.getNombre(), c);
    }

    private Socio socio(int numero) throws GimnasioException {
        Socio s = socios.get(numero);
        if (s == null) throw new GimnasioException("No existe el socio #" + numero);
        return s;
    }

    private Clase clase(String nombre) throws GimnasioException {
        Clase c = clases.get(nombre);
        if (c == null) throw new GimnasioException("No existe la clase " + nombre);
        return c;
    }

    // Clases en las que el socio tiene plaza (las de la lista de espera no cuentan)
    private int clasesDe(Socio s) {
        int n = 0;
        for (Clase c : clases.values()) {
            if (c.tieneInscrito(s)) n++;
        }
        return n;
    }

    // Devuelve true si consigue plaza y false si queda en espera
    public boolean apuntar(int numSocio, String nombreClase) throws GimnasioException {
        Socio s = socio(numSocio);
        Clase c = clase(nombreClase);
        if (!s.isAlCorriente()) {
            throw new GimnasioException(s + " tiene recibos pendientes");
        }
        if (c.estaApuntado(s)) {
            throw new GimnasioException(s + " ya está apuntado a " + nombreClase);
        }
        if (clasesDe(s) >= s.getCuota().getClasesSemana()) {
            throw new GimnasioException(s + " ya tiene las " + s.getCuota().getClasesSemana() + " clases de su cuota " + s.getCuota());
        }
        return c.apuntar(s);
    }

    // Devuelve el socio que entra desde la lista de espera (o null)
    public Socio desapuntar(int numSocio, String nombreClase) throws GimnasioException {
        Socio s = socio(numSocio);
        Clase c = clase(nombreClase);
        if (!c.estaApuntado(s)) {
            throw new GimnasioException(s + " no está apuntado a " + nombreClase);
        }
        return c.desapuntar(s);
    }

    public double facturacionMensual() {
        double total = 0;
        for (Socio s : socios.values()) {
            total += s.cuotaMensual();
        }
        return total;
    }

    public Map<String, Double> ocupacion() {
        Map<String, Double> r = new TreeMap<>();
        for (Clase c : clases.values()) {
            r.put(c.getNombre(), Math.round(c.ocupacion() * 10) / 10.0); // Redondeo a un decimal: 33.3
        }
        return r;
    }

    public Clase getClase(String nombre) throws GimnasioException {
        return clase(nombre);
    }
}
