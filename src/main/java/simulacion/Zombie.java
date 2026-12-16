package simulacion;

import java.util.Random;

/**
 *
 * @author marco
 */
public class Zombie extends Thread {
    
    private String id;
    private final Random rand = new Random();
    private final Entorno entorno;

    //Constructor
    public Zombie(String id, Entorno entorno) {
        this.id = id;
        this.entorno = entorno;
    }

    //Métodos get and set
    public String getZombieId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }


    //Metodo atacar
    public boolean atacar(AreaInsegura area) throws InterruptedException {
        entorno.esperarSiPausado(); //Bloqueamos si se pausa la simulación
        Humano objetivo = area.getHumanosEnZona().poll(); // saca al primer humano disponible del area
        
        //Comprobamos si existe el humano
        if (objetivo == null) {
            Logs.getInstance().log(id + " no encontró humanos disponibles en el área " + area.getId());
            return false;
        }

        Logs.getInstance().log(id + " va a atacar a " + objetivo.getHumanoId() + " en el área " + area.getId());
        int duracionAtaque = rand.nextInt(1000) + 500; //Simulamos la duración del ataque
        Logs.getInstance().log(objetivo.getHumanoId() + " se está defendiendo durante " + duracionAtaque + " ms...");

        //"Bloqueamos" al humano durante el ataque
        synchronized (objetivo) {
            Thread.sleep(duracionAtaque); // el humano está "ocupado"
        }
        //Simulamos  probabilidades que el humano se defienda del ataque recibido son de 2/3.
        boolean defensaExitosa = rand.nextInt(3) < 2;

        //Si la defensa es exitosa marcamos al humano y no recolecta comida
        if (defensaExitosa) {
            objetivo.setMarcado(true);
            objetivo.setComidaRecolectada(0);
            Logs.getInstance().log(objetivo.getHumanoId() + " se DEFENDIÓ con éxito. Queda marcado y huye.");

        } else { //Si el zombie lo mata, marcamos como muerto
            objetivo.setVivo(false);
            Logs.getInstance().log(objetivo.getHumanoId() + " ha MUERTO y renace como zombi.");
            //Registramos la muerte
            entorno.registrarMuerte(this.id);
            //Creamos un nuevo zombie y lo lanzamos
            Zombie nuevoZombi = new Zombie("Z" + objetivo.getHumanoId().substring(1), entorno);
            entorno.agregarZombi(nuevoZombi);
            nuevoZombi.start();               

        }

        return true;
    }

    //Metodo run
    @Override
    public void run() {
        Logs.getInstance().log("El zombie " + id + " ha iniciado su ciclo.");
        try {
            while (true) { //Ciclo de manera infinita
                entorno.esperarSiPausado();//Bloqueamos si se pausa la simulación
                //Entra en una area aleatoria de la zona de riesgo
                AreaInsegura area = entorno.getZonaRiesgo().entrarZonaAleatoria(this);
                int index = area.getId();
                atacar(area); // Ataca en esa area

                // Espera obligatoria (2 a 3 segundos) tras cada intento
                int espera = rand.nextInt(1000) + 2000;
                Thread.sleep(espera);
                //Bloqueamos si se pausa la simulación
                entorno.esperarSiPausado();
                //Sale de esa area
                entorno.getZonaRiesgo().salirZonaZ(this, index);
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            Logs.getInstance().log(id + " ha sido interrumpido.");
        }
    }

}
