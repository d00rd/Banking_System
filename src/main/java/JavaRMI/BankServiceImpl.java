package JavaRMI;

import java.rmi.server.UnicastRemoteObject;
import java.rmi.RemoteException;

public class BankServiceImpl extends UnicastRemoteObject implements BankService{

    protected BankServiceImpl() throws RemoteException {
        super();
    }

    @Override
    public void add(int id, float amount) throws RemoteException {
        assert Account.getAccount(id) != null;
        Account.getAccount(id).Add(amount);
    }

    @Override
    public void withdraw(int id, float amount) throws RemoteException {
        assert Account.getAccount(id) != null;
        try{
            Account.getAccount(id).Withdraw(amount);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void transfer(int idFrom, int idTo, float amount) throws RemoteException {
        assert Account.getAccount(idFrom) != null;
        try{
            Account.getAccount(idFrom).Transfer(Account.getAccount(idTo), amount);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public float query(int id) throws RemoteException {
        assert Account.getAccount(id) != null;
        return Account.getAccount(id).Query();
    }
}
