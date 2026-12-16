package rmi;

import simulacion.Entorno;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.Arrays;
import java.util.List;

/**
 *
 * @author javir
 */
public class MonitorRemoteImpl extends UnicastRemoteObject implements MonitorRemoto {

    private final Entorno entorno;

    public MonitorRemoteImpl(Entorno entorno) throws RemoteException {
        this.entorno = entorno;
    }

    @Override
    public int getHumanosEnRefugio() {
        return entorno.getZonaRefugio().getNumeroTotalHumanos();
    }

    @Override
    public List<Integer> getHumanosEnTuneles() {
        return Arrays.stream(entorno.getTodosLosTuneles())
                .map(t -> t.getNumeroTotalHumanos())
                .toList();
    }

    @Override
    public List<Integer> getHumanosEnZonasInseguras() {
        return Arrays.stream(entorno.getZonaRiesgo().getZonas())
                .map(z -> z.getHumanosEnZona().size())
                .toList();
    }

    @Override
    public List<Integer> getZombisEnZonasInseguras() {
        return Arrays.stream(entorno.getZonaRiesgo().getZonas())
                .map(z -> z.getZombisEnZona().size())
                .toList();
    }

    @Override
    public List<String> getRankingZombisLetales() {
        return entorno.getRankingZombis();
    }

    @Override
    public int getMuertesZombi(String id) throws RemoteException {
        return entorno.getMuertesDeZombi(id);
    }

    @Override
    public void pausarSimulacion() throws RemoteException {
        entorno.pausar();
    }

    @Override
    public void reanudarSimulacion() throws RemoteException {
        entorno.reanudar();
    }

    @Override
    public boolean estaPausado() throws RemoteException {
        return entorno.isPausado();
    }

    @Override
    public void ping() throws RemoteException {
        // Método vacío usado solo para verificar si la conexión sigue viva
    }

}
