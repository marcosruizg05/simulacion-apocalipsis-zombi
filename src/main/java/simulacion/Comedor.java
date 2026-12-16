package simulacion;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.Semaphore;
import java.util.Random;

/**
 *
 * @author javir
 */
public class Comedor {

    private final BlockingQueue<Humano> colaParaComer = new LinkedBlockingQueue<>();
    private final Semaphore comidaDisponible = new Semaphore(0, true);
    private final Random rand = new Random();

    //Metodos get
    public Semaphore getComidaDisponible() {
        return comidaDisponible;
    }

    public List<Humano> getHumanosEnComedor() {
        return new ArrayList<>(colaParaComer);
    }

    public int getNumeroHumanos() {
        return colaParaComer.size();
    }

    //Metodos para entrar y salir del comedor
    public void entrarZona(Humano h) throws InterruptedException {
        colaParaComer.put(h);
        Logs.getInstance().log(h.getHumanoId() + " ha ENTRADO al COMEDOR");
    }

    public void salirZona(Humano h) {
        if (colaParaComer.remove(h)) {
            Logs.getInstance().log(h.getHumanoId() + " ha SALIDO del COMEDOR");
        }
    }

    // Método para añadir comida al almacen
    public void entregarComida(Humano h, int comidaRecolectada) {
        comidaDisponible.release(comidaRecolectada);
        h.setComidaRecolectada(0);
        Logs.getInstance().log(h.getHumanoId() + " ha entregado " + comidaRecolectada + " piezas de comida.");
    }

    //Método de comer 
    public void comer(Humano h) throws InterruptedException {

        entrarZona(h);//Entra en el comedor

        Logs.getInstance().log(h.getHumanoId() + " ha llegado al COMEDOR y está esperando comida...");

        comidaDisponible.acquire(); //Intenta acceder a la comida

        Logs.getInstance().log(h.getHumanoId() + " ha empezado a comer...");
        Thread.sleep(rand.nextInt(2000) + 3000); //Simulamos la espera

        Logs.getInstance().log(h.getHumanoId() + " ha terminado de comer.");

        salirZona(h);//Sale del comedor
    }
}
