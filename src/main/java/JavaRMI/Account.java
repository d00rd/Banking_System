package JavaRMI;

import java.util.HashMap;

public class Account {
    private int id;
    private String owner;
    private float balance;

    public static HashMap<Integer, Account> accountList = new HashMap<>();

    public Account(int id, String owner, int balance) {
        this.id = id;
        this.owner = owner;
        this.balance = balance;

        accountList.putIfAbsent(id, this);
    }

    public void Add(float amount){
        balance += amount;
    }

    public void Withdraw(float amount) throws Exception{
        if(amount > balance)
            throw new Exception();
        balance -= amount;
    }

    public void Transfer(Account account, float amount) throws Exception{
        if(account == null)
            throw new Exception();
        this.Withdraw(amount);
        account.Add(amount);
    }

    public float Query(){
        return balance;
    }

    public static Account getAccount(int id){
        return accountList.getOrDefault(id, null);
    }
}
