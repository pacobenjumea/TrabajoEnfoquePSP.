package concesionario;

import java.util.concurrent.Semaphore;

// Clase para controlar los cuatro coches  del concesionario
public class GestorVehiculos {

    // Semáforo para limitar a 4 personas a la vez
    // El 'true' es para que sea justo y pasen en orden de llegada
    private Semaphore semaforo = new Semaphore(4, true);

    // Array de cuatro coches  para saber qué coche está libre (false = libre, true = ocupado)
    private boolean[] coches = new boolean[4];

    // Método para coger un coche
    public int cogerVehiculo(String nombreCliente) {
        int numeroCoche = -1; // -1 significa que no tiene coche todavía

        try {
            // Intentamos entrar. Si hay 4 dentro, aquí se espera el hilo.
            semaforo.acquire();

            // Buscamos un coche libre en el array
            // Usamos synchronized para que no se crucen los hilos al mirar el array
            synchronized (this) {
                for (int i = 0; i < 4; i++) {
                    if (coches[i] == false) { // Si el coche 'i' está libre
                        coches[i] = true;     // Lo marcamos como ocupado
                        numeroCoche = i + 1;  // El coche es el i + 1 (para que sea 1, 2, 3 o 4)
                        break; // Ya tenemos coche, salimos del bucle
                    }
                }
            }

            // Mensaje del coche que se coge y quien
            System.out.println(nombreCliente + "... probando vehículo... " + numeroCoche);
        // capturaria un aexcepción si la hubiese
        } catch (InterruptedException e) {
            System.out.println("Error en el hilo");
        }

        return numeroCoche;
    }

    // Método para soltar el coche cuando terminan
    public void soltarVehiculo(int numeroCoche, String nombreCliente) {
        // Mensaje de que ha terminado
        System.out.println(nombreCliente + "... terminó de probar el vehículo... " + numeroCoche);

        // Ponemos el coche como libre otra vez
        synchronized (this) {
            coches[numeroCoche - 1] = false;
        }

        // Soltamos el permiso del semáforo para que entre otro
        semaforo.release();
    }
}