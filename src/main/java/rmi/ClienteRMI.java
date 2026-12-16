package rmi;

import interfaz.Remoto;
import java.net.MalformedURLException;
import java.rmi.Naming;
import java.rmi.NotBoundException;
import java.rmi.RemoteException;
import javax.swing.JFrame;
import javax.swing.SwingUtilities;

/**
 *
 * @author marco
 */
public class ClienteRMI {

    private static final String RMI_URL = "rmi://localhost/Monitor";
    private MonitorRemoto monitor;

    // Conexión inicial al monitor remoto
    public ClienteRMI() {
        conectar();
    }

    // Intenta conectar al monitor remoto
    private void conectar() {
        try {
            monitor = (MonitorRemoto) Naming.lookup(RMI_URL);
            System.out.println("Conectado al servidor RMI.");
        } catch (NotBoundException | MalformedURLException | RemoteException e) {
            monitor = null;
            System.err.println("No se pudo conectar al servidor RMI: " + e.getMessage());
        }
    }

    // Devuelve el monitor remoto, reconectando si se perdió la conexión
    public MonitorRemoto getMonitor() {
        try {
            if (monitor != null) {
                monitor.ping(); // Verifica si sigue activo
            } else {
                conectar(); // Intenta conectar si era null
            }
        } catch (RemoteException e) {
            System.err.println("Conexión perdida. Reintentando...");
            conectar(); // Reconecta si se pierde
        }
        return monitor;
    }

    // Método main que lanza la interfaz Remoto
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            ClienteRMI cliente = new ClienteRMI(); // Crea el cliente RMI
            Remoto remoto = new Remoto(cliente);   // Pasa el cliente a la interfaz

            JFrame frame = new JFrame("Estadísticas del Apocalipsis Zombi");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setContentPane(remoto);
            frame.pack();
            frame.setLocationRelativeTo(null); // Centra la ventana
            frame.setVisible(true);
        });
    }
}
