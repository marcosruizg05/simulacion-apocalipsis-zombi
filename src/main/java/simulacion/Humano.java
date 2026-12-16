package simulacion;

/**
 *
 * @author marco
 */
public class Humano extends Thread {

    private String id;
    private boolean marcado = false;
    private boolean vivo = true;
    private int comidaRecolectada = 0;
    private final Entorno entorno;

    //Constructor
    public Humano(String id, Entorno entorno) {
        this.id = id;
        this.entorno = entorno;
    }
    //Métodos get y set
    public String getHumanoId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public boolean isMarcado() {
        return marcado;
    }

    public void setMarcado(boolean marcado) {
        this.marcado = marcado;
    }

    public boolean isVivo() {
        return vivo;
    }

    public void setVivo(boolean vivo) {
        this.vivo = vivo;
    }

    public int getComidaRecolectada() {
        return comidaRecolectada;
    }

    public void setComidaRecolectada(int comidaRecolectada) {
        this.comidaRecolectada = comidaRecolectada;
    }
    //Método para recolectar comida de la zona insegura
    public void recolectarComida(int area) throws InterruptedException {
        entorno.esperarSiPausado();//Se bloquea si paramos la ejecución
        //Si está muerto no recolecta comida.
        if (!vivo) {
            return;
        }
        Logs.getInstance().log(id + " está recolectando comida en el área " + area);
        Thread.sleep((int) (Math.random() * 2000 + 3000)); //Simulamos 3-5 segundos
        //Comprobamos si esta marcado
        if (!marcado) {
            this.comidaRecolectada = 2; //Si no ha sido marcado recolecta la comida
            Logs.getInstance().log(id + " ha recolectado 2 piezas de comida.");
        } else {
            this.comidaRecolectada = 0;//SI ha sido marcado regresa sin comida
            Logs.getInstance().log(id + " ha sido marcado no recoge piezas de comida.");
        }
    }
    //Método run
    @Override
    public void run() {
        Logs.getInstance().log("El humano " + id + " ha iniciado su ciclo.");
        try {
            while (vivo) {//Comprobamos que mientras esté vivo ejecuta su ciclo
                entorno.esperarSiPausado();
                // 1. Acceso en Zona común
                entorno.getZonaRefugio().getZonaComun().entrarZona(this);
                entorno.getZonaRefugio().getZonaComun().salirZona(this);
                entorno.esperarSiPausado();
                if (!vivo) {
                    break;
                }

                // 2. Salida por túnel
                //Generamos un numero aleatorio
                int tunelIndex = (int) (Math.random() * 4); // Elegir túnel aleatorio (0 a 3)
                //Sale del refugio por el tunel
                entorno.getTunel(tunelIndex).salidaRefugio(this);
                entorno.esperarSiPausado();
                if (!vivo) {
                    break;
                }

                // 4. Ir a zona de riesgo y recolectar
                entorno.getZonaRiesgo().entrarZonaRiesgo(this, tunelIndex);//Entra en la zona de riesgo
                entorno.esperarSiPausado();
                if (!vivo) {
                    break;
                }

                //Recolecta comida 
                this.recolectarComida(tunelIndex);
                //Sale de la zona de riesgo
                entorno.getZonaRiesgo().salirZona(this, tunelIndex);
                entorno.esperarSiPausado();
                if (!vivo) {
                    break;
                }

                // 5. Entrada al refugio
                entorno.getTunel(tunelIndex).entradaRefugio(this);
                entorno.esperarSiPausado();
                if (!vivo) {
                    break;
                }

                // 6. Deposita la comida en el comedor
                entorno.getZonaRefugio().getComedor().entregarComida(this, comidaRecolectada);
                entorno.esperarSiPausado();
                if (!vivo) {
                    break;
                }

                // 6.Entran en la Zona de descanso 
                entorno.getZonaRefugio().getDescanso().descansar(this);
                entorno.esperarSiPausado();
                if (!vivo) {
                    break;
                }

                // 7.Entra en la zona del comedor
                entorno.getZonaRefugio().getComedor().comer(this);
                entorno.esperarSiPausado();
                if (!vivo) {
                    break;
                }

                // 8. Si está marcado, vuelve a la zona de descanso para recuperarse
                if (marcado) {
                    entorno.getZonaRefugio().getDescanso().recuperarse(this);
                }
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println(id + " ha sido interrumpido.");
        }
    }

}
