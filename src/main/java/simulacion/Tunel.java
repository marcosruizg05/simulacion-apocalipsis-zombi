package simulacion;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/**
 *
 * @author marco
 */
public class Tunel {

    //Nombre y cerrojo
    private final String nombre;
    private final Lock lock = new ReentrantLock();
    //Para registrar a los humanos que quieren entrar
    private int esperandoEntrar;
    private Humano cruzando = null;

    // Condiciones para humanos que quieren salir o entrar
    private final Condition esperandoParaSalir = lock.newCondition();
    private final Condition esperandoParaEntrar = lock.newCondition();

    // Humanos esperando para formar grupo de salida
    private final Queue<Humano> colaSalida = new LinkedList<>();
    //ArrayList para guardar el grupo que sale
    private final List<Humano> grupoActual = new ArrayList<>();
    private final List<Humano> esperandoEntrarLista = new ArrayList<>();

    // Estado del túnel
    private boolean ocupado = false;

    //Constructor
    public Tunel(String nombre) {
        this.nombre = nombre;
    }

    //Metodos get
    public String getNombre() {
        return nombre;
    }
    //Método que devuelve solo los humanos que están esperarndo para salir
    public List<Humano> getHumanosEsperandoSalida() {
        lock.lock();
        try {
            return grupoActual.stream()
                    .filter(h -> h != cruzando)
                    .toList(); // Devuelve solo los que esperan aún
        } finally {
            lock.unlock();
        }
    }
    //Método que devuelve solo los humanos que están esperarndo para entrar
    public List<Humano> getHumanosEsperandoEntrada() {
        lock.lock();
        try {
            return esperandoEntrarLista.stream()
                    .filter(h -> h != cruzando)
                    .toList();
        } finally {
            lock.unlock();
        }
    }

    public Humano getCruzando() {
        return cruzando;
    }

    //Método que devuelve en número total de humanos que estan en la zona de los túneles
    public int getNumeroTotalHumanos() {
        lock.lock();
        try { //Cogemos los humanos que esperan para entrar, para salir el grupo actual y los que están cruzando
            int total = esperandoEntrarLista.size() + colaSalida.size() + grupoActual.size();
            if (cruzando != null) {
                total += 1;
            }
            return total;
        } finally {
            lock.unlock();
        }
    }

    //Método de entrada al refugio
    public void entradaRefugio(Humano humano) throws InterruptedException {
        if (!humano.isVivo()) {//Comprobamos si está vivo
            Logs.getInstance().log(humano.getHumanoId() + " no puede entrar porque no está vivo.");
            return;
        }
        //Coge el cerrojo
        lock.lock();
        try {
            esperandoEntrar++;
            esperandoEntrarLista.add(humano);//Añadimos a la cola de espera
            while (ocupado) {   //Mientras haya alguien cruzando se queda bloqueado
                Logs.getInstance().log(humano.getHumanoId() + " espera para ENTRAR por " + nombre);
                esperandoParaEntrar.await();
            }
            ocupado = true; //Cruza el tunel
            Logs.getInstance().log(humano.getHumanoId() + " ENTRA por " + nombre);
        } finally {
            lock.unlock(); //Libera el cerrojo
        }

        // Mostrar en la GUI que está cruzando
        cruzando = humano;
        Thread.sleep(1000); // Cruza el túnel
        cruzando = null;
        //Adquiere el lock
        lock.lock();
        try { //Quitamos de la cola de espera
            ocupado = false;
            esperandoEntrar--;
            esperandoEntrarLista.remove(humano);
            if (esperandoEntrar > 0) { //Liberamos a los que están esperando para entrar
                esperandoParaEntrar.signal();
            } else if (!colaSalida.isEmpty()) { //Si no hay nadie para entrar, avisamos a los que quieren salir
                esperandoParaSalir.signal();
            }
            Logs.getInstance().log(humano.getHumanoId() + " ha cruzado ENTRANDO por " + nombre);
        } finally {
            lock.unlock();
        }
    }

    //Método para la salida del refugio
    public void salidaRefugio(Humano humano) throws InterruptedException {
        // Si el humano no está vivo, no puede salir por el túnel
        if (!humano.isVivo()) {
            Logs.getInstance().log(humano.getHumanoId() + " no puede salir porque no está vivo.");
            return;
        }

        // Se adquiere el cerrojo para trabajar con las estructuras del túnel
        lock.lock();
        try {
            // Se añade el humano a la cola de salida del túnel
            colaSalida.add(humano);
            Logs.getInstance().log(humano.getHumanoId() + " añadido a cola de Salida del " + nombre + ", tamaño: " + colaSalida.size());

            // Se notifica a todos los que están esperando para salir, por si se puede formar grupo
            esperandoParaSalir.signalAll();

            // Mientras el humano no esté en el grupo actual, el túnel esté ocupado o haya humanos esperando entrar, espera
            while (!grupoActual.contains(humano) || ocupado || esperandoEntrar > 0) {
                // Si no hay grupo actual, hay al menos 3 esperando y nadie quiere entrar, se forma un nuevo grupo
                if (grupoActual.isEmpty() && colaSalida.size() >= 3 && esperandoEntrar == 0 && !ocupado) {
                    for (int i = 0; i < 3; i++) {
                        grupoActual.add(colaSalida.poll()); // Se sacan 3 humanos de la cola y se forman en grupo
                    }
                    Logs.getInstance().log("Grupo formado por " + nombre + ": "
                            + grupoActual.stream().map(Humano::getHumanoId).toList());

                    // Se despiertan los hilos para que revisen si ya forman parte del grupo
                    esperandoParaSalir.signalAll();
                }
                // Espera a que cambie alguna condición
                esperandoParaSalir.await();
            }

            // El humano ya puede cruzar, se marca el túnel como ocupado
            ocupado = true;
            Logs.getInstance().log(humano.getHumanoId() + " SALE por " + nombre);
        } finally {
            // Se libera el cerrojo
            lock.unlock();
        }

        // El humano cruza el túnel
        cruzando = humano;
        Thread.sleep(1000);
        cruzando = null;

        // Se vuelve a adquirir el cerrojo para actualizar el estado del túnel
        lock.lock();
        try {
            // El túnel ya no está ocupado y se elimina al humano del grupo
            ocupado = false;
            grupoActual.remove(humano);

            // Si el grupo actual se vacía y hay suficientes humanos esperando, se forma otro grupo
            if (grupoActual.isEmpty() && colaSalida.size() >= 3 && esperandoEntrar == 0) {
                for (int i = 0; i < 3; i++) {
                    grupoActual.add(colaSalida.poll());
                }
                Logs.getInstance().log("Grupo formado por " + nombre + ": "
                        + grupoActual.stream().map(Humano::getHumanoId).toList());
            }

            // Se da prioridad a los que esperan entrar, si no, se despiertan los que esperan salir
            if (esperandoEntrar > 0) {
                esperandoParaEntrar.signal();
            } else {
                esperandoParaSalir.signalAll();
            }

            Logs.getInstance().log(humano.getHumanoId() + " ha cruzado SALIENDO por " + nombre);
        } finally {
            // Se libera el cerrojo
            lock.unlock();
        }
    }

}
