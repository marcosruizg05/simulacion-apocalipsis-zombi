package simulacion;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 *
 * @author marco
 */
public class ZonaRiesgo {

    private final AreaInsegura[] zonas = new AreaInsegura[4];
    private final Random rand = new Random();

    //Constructor
    public ZonaRiesgo() {
        for (int i = 0; i < 4; i++) {
            zonas[i] = new AreaInsegura(i);
        }
    }

    //Metodos get
    public AreaInsegura[] getZonas() {
        return zonas;
    }

    public AreaInsegura getArea(int index) {
        return zonas[index];
    }
    
    public List<Humano> getHumanosEnZona(int index) {
        return new ArrayList<>(zonas[index].getHumanosEnZona());
    }

    public List<Zombie> getZombisEnZona(int index) {
        return new ArrayList<>(zonas[index].getZombisEnZona());
    }


    // Método para entrar los Humanos a una de las zonas inseguras.
    public void entrarZonaRiesgo(Humano h, int indice) {
        zonas[indice].entrarHumano(h);
    }

    public void salirZona(Humano h, int index) {
        zonas[index].salirHumano(h);
    }

    //Metdos para entrar y salir a las areas inseguras por zombies
    public void entrarZonaRiesgoZ(Zombie z, int indice) {
        zonas[indice].entrarZombie(z);
    }

    public void salirZonaZ(Zombie z, int index) {
        zonas[index].salirZombie(z);
    }

    // Entrada del zombi en una zona aleatoria
    public AreaInsegura entrarZonaAleatoria(Zombie z) {
        int index = rand.nextInt(zonas.length);
        zonas[index].entrarZombie(z);
        return zonas[index];
    }

}
