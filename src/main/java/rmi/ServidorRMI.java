package rmi;

import simulacion.Entorno;
import java.rmi.Naming;
import java.rmi.registry.LocateRegistry;
import java.rmi.server.ExportException;

/**
 *
 * @author marco
 */
public class ServidorRMI {

    // Constructor privado: evita que se cree una instancia de esta clase desde fuera
    // ya que solo proporciona un método estático para iniciar el servidor RMI.
    private ServidorRMI() {
        // Constructor privado para evitar instanciación
    }

    // Método estático para iniciar el servidor RMI con el entorno proporcionado
    public static void iniciar(Entorno entorno) {
        try {
            // Intenta crear un registro RMI en el puerto 1099
            try {
                LocateRegistry.createRegistry(1099); // Crea el registro si no existe
                System.out.println("Registro RMI creado en el puerto 1099.");
            } catch (ExportException e) {
                // Si ya hay un registro en ese puerto, lo informa sin lanzar excepción crítica
                System.out.println("Registro RMI ya estaba iniciado.");
            }

            // Crea una instancia del monitor remoto implementado, pasándole el entorno real
            MonitorRemoto monitor = new MonitorRemoteImpl(entorno);

            // Asocia el nombre "Monitor" con el objeto remoto, para que los clientes puedan buscarlo
            Naming.rebind("rmi://localhost/Monitor", monitor);

            // Confirmación por consola
            System.out.println("Servidor RMI registrado correctamente como 'Monitor'.");

        } catch (Exception e) {
            // En caso de cualquier error, se informa con el stack trace
            System.err.println("Error iniciando RMI:");
            e.printStackTrace();
        }
    }
}
