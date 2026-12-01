//Autor: JAPR
//Fecha: 30/Nov/2026
//Clase PruebaSemaforo.java
//Prueba el ciclo del semáforo, el botón de peatón, la avería, el historial y el cruce peatonal.

//Carpeta a la que pertenece
package semaforo;

//Nombre de la clase
public class PruebaSemaforo {

    // Método main o puerta de entrada
    public static void main(String[] args) {

        // Creamos el semáforo y probamos un ciclo completo
        Semaforo s = new Semaforo("Calle Mayor");
        System.out.println("--- Ciclo completo ---");
        System.out.println(s);
        s.avanzar(35);  // Rojo dura 35: pasa a verde
        System.out.println("+35 s: " + s);
        s.avanzar(30);  // Verde dura 30: pasa a ámbar
        System.out.println("+30 s: " + s);
        s.avanzar(5);   // Ámbar dura 5: pasa a rojo
        System.out.println("+5 s:  " + s);
        s.avanzar(140); // Dos ciclos de 70 s: vuelve a estar en rojo al principio
        System.out.println("+140 s: " + s);

        // Probamos el botón de peatón
        System.out.println("\n--- Botón de peatón ---");
        s.avanzar(40); // 35 de rojo y 5 de verde: le quedan 25 de verde
        System.out.println("Antes:  " + s);
        System.out.println("¿Recortado? " + s.pulsarBotonPeaton() + " -> " + s);
        System.out.println("¿Otra vez? " + s.pulsarBotonPeaton()); // Ya le quedan 10: no hace nada

        // Probamos la avería y la reparación
        System.out.println("\n--- Avería ---");
        s.averia();
        s.avanzar(500);
        System.out.println("Tras 500 s averiado: " + s);
        s.reparar();
        System.out.println("Reparado: " + s);
        try {
            s.reparar();
        } catch (IllegalStateException e) {
            System.out.println("Error: " + e.getMessage());
        }

        // Mostramos el historial
        System.out.println("\n--- Historial ---");
        for (String linea : s.getHistorial()) {
            System.out.println("  " + linea);
        }

        // Probamos el cruce peatonal
        System.out.println("\n--- Cruce peatonal ---");
        CrucePeatonal cruce = new CrucePeatonal();
        int[] pasos = {0, 35, 10, 20, 5};
        for (int p : pasos) {
            cruce.avanzar(p);
            System.out.println("+" + p + " s -> " + cruce);
        }
    }
}
