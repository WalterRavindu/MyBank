
public class BankAccount {

    String accountHolder;
    String accountNumber;
    double balance;

    // Constructor
    public BankAccount(String holder, String number, double initialBalance) {
        accountHolder = holder;
        accountNumber = number;
        balance = initialBalance;
    }

    // Method

    // display balance
    public void displayBalance() {
        System.out.println("Balance: " + balance);
    }

    // deposit
    public void deposit(double amount) throws InvalidAmountException{
        if(amount < 0){
            throw new InvalidAmountException("Deposit amount cannot be negative: " + amount);
        }        
            this.balance = balance + amount;       
    }

    // withdraw
    public void withdraw(double amount) throws InvalidAmountException{
        if(amount>this.balance){
            throw new InvalidAmountException("You don't have enough balance to withdraw: " + amount);
        }
        this.balance = balance - amount;
    }




}
