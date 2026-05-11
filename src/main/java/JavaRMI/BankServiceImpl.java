package JavaRMI;

import java.rmi.server.UnicastRemoteObject;
import java.rmi.RemoteException;

public class BankServiceImpl extends UnicastRemoteObject implements BankService {

    protected BankServiceImpl() throws RemoteException {
        super();
    }

    @Override
    public void add(int id, float amount) throws RemoteException {
        Account account = Account.getAccount(id);

        if (account == null) {
            throw new RemoteException("Account not found: " + id);
        }

        synchronized (account) {
            account.Add(amount);
        }
    }

    @Override
    public void withdraw(int id, float amount) throws RemoteException {
        Account account = Account.getAccount(id);

        if (account == null) {
            throw new RemoteException("Account not found: " + id);
        }

        synchronized (account) {
            try {
                account.Withdraw(amount);
            } catch (Exception e) {
                throw new RemoteException("Withdraw failed", e);
            }
        }
    }

    @Override
    public void transfer(int idFrom, int idTo, float amount) throws RemoteException {
        Account from = Account.getAccount(idFrom);
        Account to = Account.getAccount(idTo);

        if (from == null) {
            throw new RemoteException("Source account not found: " + idFrom);
        }

        if (to == null) {
            throw new RemoteException("Destination account not found: " + idTo);
        }

        Account firstLock;
        Account secondLock;

        if (idFrom < idTo) {
            firstLock = from;
            secondLock = to;
        } else {
            firstLock = to;
            secondLock = from;
        }

        synchronized (firstLock) {
            synchronized (secondLock) {
                try {
                    from.Transfer(to, amount);
                } catch (Exception e) {
                    throw new RemoteException("Transfer failed", e);
                }
            }
        }
    }

    @Override
    public float query(int id) throws RemoteException {
        Account account = Account.getAccount(id);

        if (account == null) {
            throw new RemoteException("Account not found: " + id);
        }

        synchronized (account) {
            return account.Query();
        }
    }
}