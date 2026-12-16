package simulacion;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

/**
 *
 * @author javir
 */
public class ZonaComun {

    //Cola para almacenar a los humanos
    private final BlockingQueue<Humano> colaHumanos;

    //Contructor
    public ZonaComun() {
        this.colaHumanos = new LinkedBlockingQueue<>();
    }

    //Métodos get
    public BlockingQueue<Humano> getColaHumanos() {
        return colaHumanos;
    }

    public int getNumeroHumanos() {
        return colaHumanos.size();
    }


    public List<Humano> getHumanos() {
        return new ArrayList<>(colaHumanos); // copia para seguridad de concurrencia
    }

    //Métodos para entrar y salir
    public void entrarZona(Humano h) {
        try {
            colaHumanos.put(h);//Incluimos el humano en la cola
            Logs.getInstance().log(h.getHumanoId() + " ha entrado en la ZONA COMÚN");

            //Simulamos el tiempo de preparación
            long tiempoPreparacion = (long) (Math.random() * 1000 + 1000);
            Thread.sleep(tiempoPreparacion);

            Logs.getInstance().log(h.getHumanoId() + " ha terminado de prepararse en la ZONA COMÚN");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public void salirZona(Humano h){
        if (colaHumanos.remove(h)) {
            Logs.getInstance().log(h.getHumanoId() + " ha salido de la ZONA COMÚN");
        }
    }

}
