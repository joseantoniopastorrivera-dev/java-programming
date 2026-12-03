//Autor: JAPR
//Fecha: 03/Dic/2026
//Clase ListaReproduccion.java
//Lista de hasta 20 medios de cualquier tipo que se reproducen uno tras otro.

//Carpeta a la que pertenece
package reproductor_multimedia;

//Nombre de la clase
public class ListaReproduccion {

    // 1.Atributos
    private final Medio[] medios = new Medio[20];
    private int cantidad;

    // 4.Métodos
    public boolean agregar(Medio m) {
        if (cantidad == medios.length) {
            return false;
        }
        medios[cantidad++] = m;
        return true;
    }

    public int duracionTotal() {
        int total = 0;
        for (int i = 0; i < cantidad; i++) {
            total += medios[i].getDuracion();
        }
        return total;
    }

    // MÉTODO QUE REPRODUCE TODO: cada objeto ejecuta SU versión de reproducir (polimorfismo)
    public void reproducirTodo() {
        for (int i = 0; i < cantidad; i++) {
            System.out.println("  " + medios[i].reproducir());
        }
    }

    // MÉTODO QUE CUENTA CUÁNTOS HAY DE UNA CLASE
    public int contar(Class<?> tipo) {
        int n = 0;
        for (int i = 0; i < cantidad; i++) {
            if (tipo.isInstance(medios[i])) { // isInstance es como instanceof pero con la clase en una variable
                n++;
            }
        }
        return n;
    }
}
