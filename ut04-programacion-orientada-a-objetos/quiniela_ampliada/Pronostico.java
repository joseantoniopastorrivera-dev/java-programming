//Autor: JAPR
//Fecha: 28/Nov/2026
//Clase Pronostico.java
//Un partido de la quiniela con los signos apostados (sencillo, doble o triple).

//Carpeta a la que pertenece
package quiniela_ampliada;

//Importamos EnumSet, un conjunto especializado para enums: rápido y sin repetidos
import java.util.EnumSet;

//Nombre de la clase
public class Pronostico {

    // 1.Atributos
    private final String partido;
    private final EnumSet<Signo> signos;

    // 2.Constructor
    // "String signos" recibe, por ejemplo, "1X" para un doble
    public Pronostico(String partido, String signos) {
        this.partido = partido;
        this.signos = EnumSet.noneOf(Signo.class); // Creamos un conjunto vacío de Signo
        for (char c : signos.toCharArray()) {      // toCharArray: recorremos la cadena letra a letra
            this.signos.add(Signo.desdeCaracter(c)); // Un Set ignora los repetidos ("11" = "1")
        }
        // Comprobamos que hay al menos un signo
        if (this.signos.isEmpty()) {
            throw new IllegalArgumentException("El partido " + partido + " no tiene ningún signo");
        }
    }

    // 3.Métodos
    // Devolvemos cuántos signos tiene: 1 = sencillo, 2 = doble, 3 = triple
    public int numeroSignos() {
        return signos.size();
    }

    // Se acierta si el resultado está entre los signos apostados
    public boolean acierta(Signo resultado) {
        return signos.contains(resultado);
    }

    // 4.toString
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder(); // Es más eficiente que sumar Strings en un bucle
        for (Signo s : signos) {
            sb.append(s.getCaracter());
        }
        return String.format("%-28s %s", partido, sb); // Alineamos los signos en columna
    }
}
