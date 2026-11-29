//Autor: JAPR
//Fecha: 29/Nov/2026
//Clase Moto.java

package flota_ampliada;

public final class Moto extends Vehiculo { // final: no tiene sentido heredar de Moto
    private final int cilindrada;

    public Moto(String matricula, String marca, String modelo, int cilindrada) {
        super(matricula, marca, modelo);
        this.cilindrada = cilindrada;
    }

    @Override
    public double precioDia() {
        return cilindrada > 500 ? 35 : 25;
    }
}
