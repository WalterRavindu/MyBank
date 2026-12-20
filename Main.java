
public class Main {
    public static void main(String[] args) {

        BankAccount account1 =
            new BankAccount("John", "ACC001", 5000);

        BankAccount account2 =
            new BankAccount("David", "ACC002", 10000);

        account1.displayBalance();
        account2.displayBalance();

        // deposit test
        try {
            account1.deposit(-500);
            System.out.println("Deposit successful");
        } catch (InvalidAmountException e) {
            System.out.println("Error : " + e.getMessage());
        }

        System.out.println("Program Continues...");

        // withdraw test
        try {
            account1.withdraw(4000);
            System.out.println("Withdraw successful");
        } catch (InvalidAmountException e) {
            System.out.println("Error : " + e.getMessage());
        }

        System.out.println("Program Continues...");
    }
}
