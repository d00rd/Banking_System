package JavaRMI;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class BankClient {

    public static void main(String[] args) {
        try {
            Registry registry = LocateRegistry.getRegistry("localhost", 1099);

            BankService bankService = (BankService) registry.lookup("BankService");

            bankService.add(1, 300);
            bankService.withdraw(2, 10);
            bankService.transfer(3, 4, 50);

            System.out.println(
                    bankService.query(1) + "\n" +
                    bankService.query(2) + "\n" +
                    bankService.query(3) + "\n" +
                    bankService.query(4) + "\n"
            );

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
