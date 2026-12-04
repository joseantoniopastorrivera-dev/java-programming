//Autor: JAPR
//Fecha: 01/Dic/2026
//Clase Gimnasio.java
//Gestión del gimnasio: altas de socios, inscripciones con sus reglas, bajas, facturación y ocupación.

//Carpeta a la que pertenece
package gimnasio;

//Importamos las clases que necesitamos
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

//Nombre de la clase
public class Gimnasio {

    // 1.Atributos
    private static final int EDAD_MINIMA = 16;

    private final Map<Integer, Socio> socios = new HashMap<>();
    private final Map<String, Clase> clases = new TreeMap<>(); // Ordenadas por nombre

    // 2.Métodos
    // MÉTODO DE ALTA
    public Socio alta(String nombre, int edad, TipoCuota cuota) throws GimnasioException {
        // Comprobamos la edad mínima
        if (edad < EDAD_MINIMA) {
            throw new GimnasioException(nombre + " no tiene la edad mínima (" + EDAD_MINIMA + ")");
        }
        Socio s = new Socio(nombre, edad, cuota);
        socios.put(s.getNumero(), s);
        return s;
    }

    // Añadimos una clase. putIfAbsent devuelve la que ya había: así no borramos sus inscritos
    public void anadirClase(Clase c) throws GimnasioException {
        if (clases.putIfAbsent(c.getNombre(), c) != null) {
            throw new GimnasioException("Ya existe la clase " + c.getNombre());
        }
    }

    // Buscamos un socio por número
    private Socio socio(int numero) throws GimnasioException {
        Socio s = socios.get(numero);
        if (s == null) throw new GimnasioException("No existe el socio #" + numero);
        return s;
    }

    // Buscamos una clase por nombre
    private Clase clase(String nombre) throws GimnasioException {
        Clase c = clases.get(nombre);
        if (c == null) throw new GimnasioException("No existe la clase " + nombre);
        return c;
    }

    // Contamos las clases del socio, también las de la lista de espera: si no, al entrar desde la espera superaría su cuota
    private int clasesDe(Socio s) {
        int n = 0;
        for (Clase c : clases.values()) {
            if (c.estaApuntado(s)) n++;
        }
        return n;
    }

    // MÉTODO PARA APUNTAR
    // Devolvemos true si consigue plaza y false si queda en espera
    public boolean apuntar(int numSocio, String nombreClase) throws GimnasioException {
        Socio s = socio(numSocio);
        Clase c = clase(nombreClase);
        // Comprobamos los recibos, que no esté ya apuntado y el límite de su cuota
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

    // MÉTODO PARA DESAPUNTAR
    // Devolvemos el socio que entra desde la lista de espera (o null)
    public Socio desapuntar(int numSocio, String nombreClase) throws GimnasioException {
        Socio s = socio(numSocio);
        Clase c = clase(nombreClase);
        if (!c.estaApuntado(s)) {
            throw new GimnasioException(s + " no está apuntado a " + nombreClase);
        }
        return c.desapuntar(s);
    }

    // Sumamos lo que paga cada socio al mes
    public double facturacionMensual() {
        double total = 0;
        for (Socio s : socios.values()) {
            total += s.cuotaMensual();
        }
        return total;
    }

    // Devolvemos la ocupación de cada clase
    public Map<String, Double> ocupacion() {
        Map<String, Double> r = new TreeMap<>();
        for (Clase c : clases.values()) {
            r.put(c.getNombre(), Math.round(c.ocupacion() * 10) / 10.0); // Redondeamos a un decimal: 33.3
        }
        return r;
    }

    // 3.Getters
    public Clase getClase(String nombre) throws GimnasioException {
        return clase(nombre);
    }
}
