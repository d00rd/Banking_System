package Framework;

import RequestReply.Replier;

public class BankServer {

    public static void main(String[] args) {
        try {
            BankService bankService = new BankServiceImpl();

            new Account(1, "Bob", 3000);
            new Account(2, "Ana", 5000);
            new Account(3, "Alin", 50);
            new Account(4, "Bob", 100);

            Replier replier = new Replier("BankServer", 1099, 10);

            System.out.println("BankService is running using RequestReply on port 1099.");

            replier.start(new BankRequestTransformer(bankService));

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
