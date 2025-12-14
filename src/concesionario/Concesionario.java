package concesionario;

public class Concesionario {

    public static void main(String[] args) {

        System.out.println("APERTURA DEL CONCESIONARIO ");

        // Creamos el gestor (los coches)
        GestorVehiculos gestor = new GestorVehiculos();

        int numClientes = 9;

        // Creamos un array para guardar a los clientes y poder esperarles luego
        Cliente[] listaClientes = new Cliente[numClientes];

        // 1. Creamos y arrancamos todos los hilos
        for (int i = 0; i < numClientes; i++) {
            String nombre = "Cliente " + (i + 1);
            listaClientes[i] = new Cliente(nombre, gestor);
            listaClientes[i].start();
        }

        // 2. Esperamos a que todos terminen
        // El método .join() hace que el Main se espere a que el hilo muera
        for (int i = 0; i < numClientes; i++) {
            try {
                listaClientes[i].join();
            } catch (InterruptedException e) {
                // No hacemos nada si falla la espera
            }
        }

        // 3. Cuando el bucle de arriba termina, significa que todos han acabado
        System.out.println("\nTODOS LOS CLIENTES HAN PROBADO LOS COCHES ");
        System.out.println(" EL CONCESIONARIO HA CERRADO ");
    }
}