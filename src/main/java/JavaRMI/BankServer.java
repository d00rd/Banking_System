package JavaRMI;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.rmi.RemoteException;

public class BankServer {

    public static void main(String[] args) {
        try{
            BankService bankService = new BankServiceImpl();

            Registry registry = locateOrCreateRegistry(1099);

            if (registry == null) {
                System.out.println("No RMI registry available -  PROGRAM TERMINATED");
                return;
            }

            registry.rebind("BankService", bankService);
            System.out.println("BankService is running and bound to registry.");

            new Account(1, "Bob", 3000);
            new Account(2, "Ana", 5000);
            new Account(3, "Alin", 50);
            new Account(4, "Bob", 100);

        }catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static Registry locateOrCreateRegistry(int port) {
        try {
            Registry registry = LocateRegistry.getRegistry(port);
            registry.list(); // test if registry is alive
            System.out.println("Located existing RMI registry ");
            return registry;

        } catch (RemoteException e) {
            try {
                Registry registry = LocateRegistry.createRegistry(port);
                System.out.println("Created new RMI registry on port " + port);
                return registry;

            } catch (RemoteException ex) {
                System.err.println("Failed to create RMI registry!");
                return null;
            }
        }
    }
}
