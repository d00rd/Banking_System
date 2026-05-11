package Framework;

import java.util.concurrent.ConcurrentHashMap;

public class Account {
    private final int id;
    private final String owner;
    private float balance;

    public static ConcurrentHashMap<Integer, Account> accountList = new ConcurrentHashMap<>();

    public Account(int id, String owner, float balance) {
        this.id = id;
        this.owner = owner;
        this.balance = balance;
        accountList.putIfAbsent(id, this);
    }

    public int getId() {
        return id;
    }

    public String getOwner() {
        return owner;
    }

    public void Add(float amount) {
        balance += amount;
    }

    public void Withdraw(float amount) throws Exception {
        if (amount > balance) {
            throw new Exception("Insufficient funds in account " + id);
        }
        balance -= amount;
    }

    public void Transfer(Account account, float amount) throws Exception {
        if (account == null) {
            throw new Exception("Destination account does not exist");
        }
        this.Withdraw(amount);
        account.Add(amount);
    }

    public float Query() {
        return balance;
    }

    public static Account getAccount(int id) {
        return accountList.get(id);
    }
}
