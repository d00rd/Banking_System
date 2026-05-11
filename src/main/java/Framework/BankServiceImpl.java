package Framework;

public class BankServiceImpl implements BankService {

    @Override
    public void add(int id, float amount) throws Exception {
        Account account = Account.getAccount(id);

        if (account == null) {
            throw new Exception("Account not found: " + id);
        }

        synchronized (account) {
            account.Add(amount);
        }
    }

    @Override
    public void withdraw(int id, float amount) throws Exception {
        Account account = Account.getAccount(id);

        if (account == null) {
            throw new Exception("Account not found: " + id);
        }

        synchronized (account) {
            account.Withdraw(amount);
        }
    }

    @Override
    public void transfer(int idFrom, int idTo, float amount) throws Exception {
        Account from = Account.getAccount(idFrom);
        Account to = Account.getAccount(idTo);

        if (from == null) {
            throw new Exception("Source account not found: " + idFrom);
        }

        if (to == null) {
            throw new Exception("Destination account not found: " + idTo);
        }

        if (idFrom == idTo) {
            synchronized (from) {
                from.Transfer(to, amount);
            }
            return;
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
                from.Transfer(to, amount);
            }
        }
    }

    @Override
    public float query(int id) throws Exception {
        Account account = Account.getAccount(id);

        if (account == null) {
            throw new Exception("Account not found: " + id);
        }
        synchronized (account) {
            return account.Query();
        }
    }
}
