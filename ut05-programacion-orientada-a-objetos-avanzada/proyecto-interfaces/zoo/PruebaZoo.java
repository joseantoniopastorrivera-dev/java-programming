//Autor: JAPR
//Fecha: 30/Nov/2026
//Clase PruebaZoo.java
//Prueba el zoo: concierto, voladores, nadadores, comida y comprobaciones con instanceof.

//Carpeta a la que pertenece
package zoo;

//Nombre de la clase
public class PruebaZoo {

    // Método main o puerta de entrada
    public static void main(String[] args) {
        int fallos = 0;

        // Creamos el zoo y añadimos los animales
        Zoo zoo = new Zoo();
        zoo.anadir(new Aguila("Real", 6));
        zoo.anadir(new Pinguino("Pingu", 3));
        zoo.anadir(new Pato("Donald", 2));
        Animal simba = new Leon("Simba", 8); // Guardamos la referencia para usarlo después
        zoo.anadir(simba);
        zoo.anadir(new Pato("Lucas", 4));

        // Cada uno hace su sonido
        System.out.println("--- Concierto (polimorfismo) ---");
        zoo.concierto();

        // Mostramos los voladores
        System.out.println("\n--- Voladores ---");
        for (Volador v : zoo.voladores()) {
            // v es de tipo Volador: para sacar el nombre hay que volver a verlo como Animal
            System.out.println("  " + ((Animal) v).getNombre() + " " + v.volar());
        }

        // Mostramos los nadadores
        System.out.println("\n--- Nadadores ---");
        for (Nadador n : zoo.nadadores()) {
            System.out.println("  " + ((Animal) n).getNombre() + " " + n.nadar());
        }

        System.out.println("\nEl que más alto vuela: " + zoo.masAlto());
        if (zoo.voladores().size() != 3 || zoo.nadadores().size() != 3) fallos++;
        if (!((Animal) zoo.masAlto()).getNombre().equals("Real")) fallos++;

        // Probamos la comida
        System.out.println("\n--- Comida ---");
        simba.comer(2000);
        System.out.println(simba + " ha comido " + simba.getComidoHoy() + " g de " + simba.racionDiaria());
        System.out.println("Con hambre: " + zoo.hambrientos());
        if (simba.getComidoHoy() != 2000 || zoo.hambrientos().size() != 5) fallos++;
        zoo.darDeComer();
        System.out.println("Tras dar de comer: " + zoo.hambrientos());
        if (!zoo.hambrientos().isEmpty()) fallos++;
        zoo.nuevoDia();
        System.out.println("Al día siguiente tienen hambre " + zoo.hambrientos().size() + " animales");
        if (zoo.hambrientos().size() != 5) fallos++;

        // Un Pato es a la vez Animal, Volador y Nadador
        Animal donald = new Pato("Prueba", 1);
        System.out.println("\n¿Pato es Volador? " + (donald instanceof Volador)
                + " | ¿Nadador? " + (donald instanceof Nadador)
                + " | ¿León es Volador? " + (new Leon("X", 1) instanceof Volador));
        if (!(donald instanceof Volador) || !(donald instanceof Nadador) || new Leon("X", 1) instanceof Volador) fallos++;

        // Probamos el error de un zoo sin voladores
        try {
            new Zoo().masAlto();
            fallos++; // Si llegamos aquí, no ha lanzado el error que esperábamos
        } catch (IllegalStateException e) {
            System.out.println("Error: " + e.getMessage());
        }

        // Veredicto final
        System.out.println(fallos == 0 ? "Todas las pruebas correctas" : "Fallos: " + fallos);
    }
}
