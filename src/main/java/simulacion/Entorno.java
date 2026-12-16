package simulacion;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/**
 *
 * @author marco
 */
public class Entorno {

    private final Tunel[] tuneles;
    private final ZonaRefugio zonaRefugio;
    private final ZonaRiesgo zonaRiesgo;
    private volatile boolean pausado = false;
    private final Lock lock = new ReentrantLock();
    private final Condition pausadoCondition = lock.newCondition();
    private final ConcurrentHashMap<String, Integer> rankingZombis = new ConcurrentHashMap<>();

    //Constructor
    public Entorno() {
        // Crear 4 túneles
        this.tuneles = new Tunel[4];
        for (int i = 0; i < 4; i++) {
            tuneles[i] = new Tunel("Túnel" + i);
        }

        // Crear las zonas internas del refugio
        ZonaComun zonaComun = new ZonaComun();
        ZonaDescanso zonaDescanso = new ZonaDescanso();
        Comedor comedor = new Comedor();

        // Crear el refugio con esas zonas
        this.zonaRefugio = new ZonaRefugio(zonaComun, zonaDescanso, comedor);

        //Creamos la zona de Riesgo
        this.zonaRiesgo = new ZonaRiesgo();
    }

    //Métodos get y set
    public Tunel getTunel(int index) {
        if (index >= 0 && index < tuneles.length) {
            return tuneles[index];
        } else {
            throw new IllegalArgumentException("Índice de túnel inválido: " + index);
        }
    }

    public Tunel[] getTodosLosTuneles() {
        return tuneles;
    }

    public ZonaRefugio getZonaRefugio() {
        return zonaRefugio;
    }

    public ZonaRiesgo getZonaRiesgo() {
        return zonaRiesgo;
    }

    public boolean isPausado() {
        return pausado;
    }

    //Metodos para pausar y reanudar la simulación
    public void pausar() {
        lock.lock();
        try {
            pausado = true;
        } finally {
            lock.unlock();
        }
    }

    public void reanudar() {
        lock.lock();
        try {
            pausado = false;
            pausadoCondition.signalAll(); // despierta a todos los que estaban en espera
        } finally {
            lock.unlock();
        }
    }
    public void esperarSiPausado() throws InterruptedException {
        lock.lock();
        try {
            while (pausado) {
                pausadoCondition.await(); // espera que reanuden
            }
        } finally {
            lock.unlock();
        }
    }

    //Métodos para las estadícticas
    //Método para agregar los zombies al ranking
    public void agregarZombi(Zombie z) {
        rankingZombis.putIfAbsent(z.getZombieId(), 0);
    }

    //Método para ver el ranking de zombies
    public List<String> getRankingZombis() {
        return rankingZombis.entrySet().stream()
                .sorted(Map.Entry.<String, Integer>comparingByValue().reversed())
                .limit(3)
                .map(e -> e.getKey() + " - " + e.getValue() + " muertes")
                .toList();
    }
    
    public void registrarMuerte(String zombieId) {
        rankingZombis.merge(zombieId, 1, Integer::sum);
    }

    public int getMuertesDeZombi(String id) {
        return rankingZombis.getOrDefault(id, 0);
    }

}
