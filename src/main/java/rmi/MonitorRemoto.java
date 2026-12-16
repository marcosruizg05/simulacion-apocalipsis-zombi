package rmi;

/**
 *
 * @author javir
 */
import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.List;

public interface MonitorRemoto extends Remote {

    int getHumanosEnRefugio() throws RemoteException;

    List<Integer> getHumanosEnTuneles() throws RemoteException;

    List<Integer> getHumanosEnZonasInseguras() throws RemoteException;

    List<Integer> getZombisEnZonasInseguras() throws RemoteException;

    List<String> getRankingZombisLetales() throws RemoteException;

    int getMuertesZombi(String id) throws RemoteException;

    void pausarSimulacion() throws RemoteException;

    void reanudarSimulacion() throws RemoteException;

    boolean estaPausado() throws RemoteException;
    
    void ping() throws RemoteException;

}
