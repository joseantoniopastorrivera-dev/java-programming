//Autor: JAPR
//Fecha: 30/Nov/2026
//Clase Cajero.java

package cajero_automatico;

import cajero_automatico.CajeroException.OperacionNoValidaException;
import cajero_automatico.CajeroException.PinIncorrectoException;
import cajero_automatico.CajeroException.TarjetaBloqueadaException;
import java.util.LinkedHashMap;
import java.util.Map;

public class Cajero {
    private static final int MAX_INTENTOS = 3;
    private static final int LIMITE_DIARIO = 600;
    private static final int[] BILLETES = {50, 20, 10}; // De mayor a menor

    private final String pinCorrecto;
    private int saldo;
    private int retiradoHoy = 0;
    private int fallos = 0;
    private boolean bloqueada = false;
    private boolean sesionAbierta = false;
    private final int[] disponibles; // Billetes que quedan de cada tipo, en el mismo orden que BILLETES

    public Cajero(String pin, int saldo, int de50, int de20, int de10) {
        if (!pin.matches("\\d{4}")) {
            throw new IllegalArgumentException("El PIN son 4 cifras");
        }
        this.pinCorrecto = pin;
        this.saldo = saldo;
        this.disponibles = new int[] {de50, de20, de10};
    }

    public void introducirPin(String pin) throws PinIncorrectoException, TarjetaBloqueadaException {
        if (bloqueada) {
            throw new TarjetaBloqueadaException();
        }
        if (!pinCorrecto.equals(pin)) {
            fallos++;
            if (fallos >= MAX_INTENTOS) {
                bloqueada = true;
                throw new TarjetaBloqueadaException();
            }
            throw new PinIncorrectoException(MAX_INTENTOS - fallos);
        }
        fallos = 0; // PIN correcto: se reinician los intentos
        sesionAbierta = true;
    }

    private void comprobarSesion() {
        if (!sesionAbierta) {
            // No comprobada: es un error de quien programa la pantalla, no del cliente
            throw new IllegalStateException("Primero hay que introducir el PIN");
        }
    }

    public int consultarSaldo() {
        comprobarSesion();
        return saldo;
    }

    // Devuelve billete → cantidad. Solo cambia el estado si todas las comprobaciones pasan
    public Map<Integer, Integer> retirar(int cantidad) throws OperacionNoValidaException {
        comprobarSesion();
        if (cantidad <= 0 || cantidad % 10 != 0) {
            throw new OperacionNoValidaException("La cantidad debe ser un múltiplo de 10 positivo");
        }
        if (retiradoHoy + cantidad > LIMITE_DIARIO) {
            throw new OperacionNoValidaException("Supera el límite diario: puede sacar " + (LIMITE_DIARIO - retiradoHoy) + " € más hoy");
        }
        if (cantidad > saldo) {
            throw new OperacionNoValidaException("Saldo insuficiente (" + saldo + " €)");
        }
        // Reparto voraz: empieza por el billete más grande. Simplificación: con billetes limitados
        // puede fallar aunque haya otra combinación (60 € sin billetes de 10: 50 + ? falla, y 3×20 valdría)
        int[] usar = new int[BILLETES.length];
        int pendiente = cantidad;
        for (int i = 0; i < BILLETES.length; i++) {
            usar[i] = Math.min(pendiente / BILLETES[i], disponibles[i]); // Los que caben y quedan
            pendiente -= usar[i] * BILLETES[i];
        }
        if (pendiente != 0) {
            throw new OperacionNoValidaException("El cajero no tiene billetes para darle " + cantidad + " €");
        }
        Map<Integer, Integer> desglose = new LinkedHashMap<>();
        for (int i = 0; i < BILLETES.length; i++) {
            disponibles[i] -= usar[i];
            if (usar[i] > 0) {
                desglose.put(BILLETES[i], usar[i]);
            }
        }
        saldo -= cantidad;
        retiradoHoy += cantidad;
        return desglose;
    }

    public void retirarTarjeta() {
        sesionAbierta = false;
    }
}
