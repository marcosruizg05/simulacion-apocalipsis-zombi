package simulacion;

/**
 *
 * @author marco
 */
public class ZonaRefugio {

    private final ZonaDescanso descanso;
    private final ZonaComun zonaComun;
    private final Comedor comedor;

    //Constructor
    public ZonaRefugio(ZonaComun zonaComun, ZonaDescanso descanso, Comedor comedor) {
        this.descanso = descanso;
        this.zonaComun = zonaComun;
        this.comedor = comedor;
    }

    //Métodos get
    public ZonaDescanso getDescanso() {
        return descanso;
    }

    public ZonaComun getZonaComun() {
        return zonaComun;
    }

    public Comedor getComedor() {
        return comedor;
    }

    public int getNumeroTotalHumanos() {
        return zonaComun.getNumeroHumanos() + descanso.getHumanosDescansando() + comedor.getNumeroHumanos();
    }

}
