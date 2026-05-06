package JavaRMI;

import java.rmi.Remote;
import java.rmi.RemoteException;

public interface BankService extends Remote{
    void add(int id, float amount) throws RemoteException;
    void withdraw(int id, float amount) throws RemoteException;
    void transfer(int idFrom, int idTo, float amount) throws RemoteException;
    float query(int id) throws RemoteException;

}
