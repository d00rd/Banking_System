package gRPC;

import java.util.HashMap;

public class Account {
    private int id;
    private String owner;
    private double balance;

    public static HashMap<Integer, Account> accountList = new HashMap<>();

    public Account(int id, String owner, double balance) {
        this.id = id;
        this.owner = owner;
        this.balance = balance;

        accountList.putIfAbsent(id, this);
    }

    public void add(double amount){
        balance += amount;
    }

    public void withdraw(double amount) throws Exception{
        if(amount > balance)
            throw new Exception();
        balance -= amount;
    }

    public void transfer(Account account, double amount) throws Exception{
        if(account == null)
            throw new Exception();
        this.withdraw(amount);
        account.add(amount);
    }

    public double query(){
        return balance;
    }

    public static Account getAccount(int id){
        return accountList.getOrDefault(id, null);
    }
}
