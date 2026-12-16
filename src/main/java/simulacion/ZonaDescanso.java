package simulacion;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.Random;

/**
 *
 * @author javir
 */
public class ZonaDescanso {

    //Cola para almacenar los humanos
    private final BlockingQueue<Humano> colaDescanso = new LinkedBlockingQueue<>();
    private final Random rand = new Random();

    //Metodos para entrar y salir de la zona de descanso
    public void entrarZona(Humano h) throws InterruptedException {
        colaDescanso.put(h);
        Logs.getInstance().log(h.getHumanoId() + " ha ENTRADO a la ZONA DE DESCANSO");
    }

    public void salirZona(Humano h) {
        if (colaDescanso.remove(h)) {
            Logs.getInstance().log(h.getHumanoId() + " ha SALIDO de la ZONA DE DESCANSO");
        }
    }

    // Descanso normal
    public void descansar(Humano h) throws InterruptedException {
        if (!h.isVivo()) {//Comprobamos si está vivo
            return;
        }
        entrarZona(h);
        Thread.sleep(rand.nextInt(2000) + 2000); // 2 a 4 segundos
        Logs.getInstance().log(h.getHumanoId() + " ha salido de la ZONA DE DESCANSO (descanso normal)");
        salirZona(h);
    }

    // Recuperación tras ataque
    public void recuperarse(Humano h) throws InterruptedException {
        if (!h.isVivo()) {
            return;
        }
        colaDescanso.put(h);
        Logs.getInstance().log(h.getHumanoId() + " ha entrado en la ZONA DE DESCANSO (recuperación por ataque)");
        Thread.sleep(rand.nextInt(2000) + 3000); // 3 a 5 segundos
        Logs.getInstance().log(h.getHumanoId() + " ha salido de la ZONA DE DESCANSO (recuperación completa)");
        salirZona(h);
    }

    // Para saber cuántos humanos hay descansando
    public int getHumanosDescansando() {
        return colaDescanso.size();
    }

    public List<Humano> getHumanosEnDescanso() {
        return new ArrayList<>(colaDescanso);
    }

}
