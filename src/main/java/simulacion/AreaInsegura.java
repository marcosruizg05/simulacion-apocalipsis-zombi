package simulacion;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

/**
 *
 * @author javir
 */
public class AreaInsegura {

    private final int id;
    private final BlockingQueue<Humano> humanosEnZona = new LinkedBlockingQueue<>();
    private final BlockingQueue<Zombie> zombisEnZona = new LinkedBlockingQueue<>();

    //Contructor
    public AreaInsegura(int id) {
        this.id = id;
    }
    //Métodos get
    public BlockingQueue<Humano> getHumanosEnZona() {
        return humanosEnZona;
    }

    public BlockingQueue<Zombie> getZombisEnZona() {
        return zombisEnZona;
    }

    public int getId() {
        return id;
    }

    //Metodos para entrar y salir de las zonas
    public void entrarZombie(Zombie z) {
        zombisEnZona.add(z);
        Logs.getInstance().log(z.getZombieId() + " ha entrado en el ÁREA INSEGURA " + id);
    }

    public void salirZombie(Zombie z) {
        zombisEnZona.remove(z);
        Logs.getInstance().log(z.getZombieId() + " ha salido del ÁREA INSEGURA " + id);
    }

    public void entrarHumano(Humano h) {
        humanosEnZona.add(h);
        Logs.getInstance().log(h.getHumanoId() + " ha entrado en el ÁREA INSEGURA " + id);
    }

    public void salirHumano(Humano h) {
        humanosEnZona.remove(h);
        Logs.getInstance().log(h.getHumanoId() + " ha salido del ÁREA INSEGURA " + id);
    }

}
