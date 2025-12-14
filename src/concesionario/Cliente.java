package concesionario;

// Clase que representa al cliente
public class Cliente extends Thread {

    private GestorVehiculos gestor; // El gestor que controla los coches
    private String cliente;         // Nombre del cliente

    // Constructor para darle nombre y pasarle el gestor
    public Cliente(String cliente, GestorVehiculos gestor) {
        this.cliente = cliente;
        this.gestor = gestor;
    }

    @Override
    public void run() {
        // 1. Intentamos coger coche
        int coche = gestor.cogerVehiculo(this.cliente);

        // Si nos ha dado un coche válido (mayor que -1)
        if (coche != -1) {
            try {
                // 2. Simulamos que lo conducimos un tiempo aleatorio (1 a  5 segundos)
                Thread.sleep((long) (Math.random() * 4000) + 1000);

            } catch (InterruptedException e) {
                // Si falla la espera, no pasa nada
            }

            // 3. Devolvemos el coche
            gestor.soltarVehiculo(coche, this.cliente);
        }
    }
}