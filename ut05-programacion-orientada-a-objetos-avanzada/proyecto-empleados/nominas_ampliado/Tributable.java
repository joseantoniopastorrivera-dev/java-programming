//Autor: JAPR
//Fecha: 28/Nov/2026
//Interfaz Tributable.java
//Contrato de todo lo que paga impuestos: salario bruto, tipo de retención y salario neto.

//Carpeta a la que pertenece
package nominas_ampliado;

//Nombre de la interfaz
// Una interfaz es un contrato: quien la implemente promete tener estos métodos
public interface Tributable {

    // 1.Métodos abstractos
    // No tienen cuerpo: son abstractos y public por defecto
    double salarioBruto();

    double tipoRetencion(); // De 0 a 1 (0,15 = 15 %)

    // 2.Métodos default
    // default (Java 8): método con cuerpo dentro de la interfaz.
    // Todas las clases que la implementen lo heredan sin escribirlo
    default double salarioNeto() {
        return salarioBruto() * (1 - tipoRetencion()); // Llama a los abstractos: cada clase pone los suyos
    }
}
