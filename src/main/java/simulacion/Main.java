package simulacion;

import interfaz.Interfaz;
import rmi.ServidorRMI;
import java.util.Random;
import javax.swing.JFrame;

/**
 *
 * @author marco
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        try {
            // 1. Crear el entorno compartido
            Entorno entorno = new Entorno();

            // 2. Iniciar el servidor
            ServidorRMI.iniciar(entorno);
            // 3. Crear interfaz gráfica de simulación
            Interfaz panelInterfaz = new Interfaz(entorno);
            JFrame frame = new JFrame("Simulación Apocalipsis Zombi");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setContentPane(panelInterfaz);
            frame.setSize(1055, 630);
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);

            // 4. Iniciar simulación
            int totalHumanos = 10000;
            System.out.println(">>> INICIANDO SIMULACIÓN CON " + totalHumanos + " HUMANOS...\n");

            //Creamos el primer zombie
            Zombie z1 = new Zombie("Z0000", entorno);
            entorno.agregarZombi(z1); // Asegura que esté en el ranking
            z1.start();

            Random random = new Random();
            //Generamos todos los humanos
            for (int i = 1; i <= totalHumanos; i++) {
                String id = String.format("H%04d", i);
                Humano humano = new Humano(id, entorno);
                humano.start();

                int delay = 500 + random.nextInt(1501); // 500–2000 ms
                Thread.sleep(delay);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
