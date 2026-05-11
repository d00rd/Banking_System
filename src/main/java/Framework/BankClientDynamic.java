package Framework;

public class BankClientDynamic {

    public static void main(String[] args) {
        try {
            BankService bankService = BankDynamicStubFactory.create("localhost", 1099);

            bankService.add(1, 300);
            bankService.withdraw(2, 10);
            bankService.transfer(3, 4, 50);

            System.out.println("Account 1: " + bankService.query(1));
            System.out.println("Account 2: " + bankService.query(2));
            System.out.println("Account 3: " + bankService.query(3));
            System.out.println("Account 4: " + bankService.query(4));

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
