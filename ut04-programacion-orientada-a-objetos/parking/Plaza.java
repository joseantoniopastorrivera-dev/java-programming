//Autor: JAPR
//Fecha: 06/Dic/2026
//Clase Plaza.java
//Plaza de un parking: guarda la matrícula del coche aparcado y el minuto en que entró.

//Carpeta a la que pertenece
package parking;

//Nombre de la clase
public class Plaza {

    // 1.Atributos
    private final int numero; // final: el número de una plaza no cambia nunca
    private String matricula; // null cuando la plaza está libre
    private int minutoEntrada;

    // 2.Constructor
    public Plaza(int numero) {
        this.numero = numero;
        this.matricula = null;
    }

    // 3.Métodos
    public boolean estaLibre() {
        return matricula == null;
    }

    public void ocupar(String matricula, int minuto) {
        this.matricula = matricula;
        this.minutoEntrada = minuto;
    }

    // Libera la plaza y devuelve los minutos que ha estado ocupada
    public int liberar(int minutoSalida) {
        int minutos = minutoSalida - minutoEntrada;
        matricula = null;
        return minutos;
    }

    // 4.Getters
    public int getNumero() {
        return numero;
    }

    public String getMatricula() {
        return matricula;
    }

    public int getMinutoEntrada() {
        return minutoEntrada;
    }

    // 5.toString
    @Override
    public String toString() {
        return "Plaza " + numero + ": " + (estaLibre() ? "libre" : matricula);
    }
}
