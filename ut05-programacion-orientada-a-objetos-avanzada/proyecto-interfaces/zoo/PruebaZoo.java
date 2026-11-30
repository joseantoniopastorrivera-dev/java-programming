//Autor: JAPR
//Fecha: 30/Nov/2026
//Programa PruebaZoo.java

package zoo;

public class PruebaZoo {
    public static void main(String[] args) {
        Zoo zoo = new Zoo();
        zoo.anadir(new Aguila("Real", 6));
        zoo.anadir(new Pinguino("Pingu", 3));
        zoo.anadir(new Pato("Donald", 2));
        zoo.anadir(new Leon("Simba", 8));
        zoo.anadir(new Pato("Lucas", 4));

        System.out.println("--- Concierto (polimorfismo) ---");
        zoo.concierto();

        System.out.println("\n--- Voladores ---");
        for (Volador v : zoo.voladores()) {
            // v es de tipo Volador: para el nombre hay que volver a verlo como Animal
            System.out.println("  " + ((Animal) v).getNombre() + " " + v.volar());
        }

        System.out.println("\n--- Nadadores ---");
        for (Nadador n : zoo.nadadores()) {
            System.out.println("  " + ((Animal) n).getNombre() + " " + n.nadar());
        }

        System.out.println("\nEl que más alto vuela: " + zoo.masAlto());

        System.out.println("\n--- Comida ---");
        Animal simba = zoo.hambrientos().get(3); // En este momento todos tienen hambre
        simba.comer(2000);
        System.out.println(simba + " ha comido " + simba.getComidoHoy() + " g de " + simba.racionDiaria());
        System.out.println("Con hambre: " + zoo.hambrientos());
        zoo.darDeComer();
        System.out.println("Tras dar de comer: " + zoo.hambrientos());
        zoo.nuevoDia();
        System.out.println("Al día siguiente tienen hambre " + zoo.hambrientos().size() + " animales");

        // Un Pato es a la vez Animal, Volador y Nadador
        Animal donald = new Pato("Prueba", 1);
        System.out.println("\n¿Pato es Volador? " + (donald instanceof Volador)
                + " | ¿Nadador? " + (donald instanceof Nadador)
                + " | ¿León es Volador? " + (new Leon("X", 1) instanceof Volador));

        try {
            new Zoo().masAlto();
        } catch (IllegalStateException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
