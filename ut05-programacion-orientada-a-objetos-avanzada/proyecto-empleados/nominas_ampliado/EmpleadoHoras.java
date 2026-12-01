//Autor: JAPR
//Fecha: 28/Nov/2026
//Clase EmpleadoHoras.java
//Empleado por horas: cobra horas por precio y, si trabaja menos de 20 horas, no tiene retención.

//Carpeta a la que pertenece
package nominas_ampliado;

//Nombre de la clase
public class EmpleadoHoras extends Empleado {

    // 1.Atributos
    private final double horas;
    private final double precioHora;

    // 2.Constructor
    public EmpleadoHoras(String nombre, String dni, double horas, double precioHora) {
        super(nombre, dni);
        this.horas = noNegativo(horas, "Las horas");
        this.precioHora = noNegativo(precioHora, "El precio por hora");
    }

    // 3.Métodos
    // Calculamos el bruto: horas por precio
    @Override
    public double salarioBruto() {
        return horas * precioHora;
    }

    // Un empleado por horas con pocas horas no tiene retención: redefinimos la del padre
    @Override
    public double tipoRetencion() {
        if (horas < 20) {
            return 0;
        }
        return super.tipoRetencion(); // En el resto de casos, usamos los tramos normales
    }
}
