
package day27.exercise16;


public class CheckingAccount extends Account implements Transaction {

    private double overdraftLimit;

    public CheckingAccount(String accountNumber, String accountHolder,
                           double balance, double overdraftLimit) {
        super(accountNumber, accountHolder, balance);
        this.overdraftLimit = overdraftLimit;
    }

    @Override
    public void deposit(double amount) {
        balance += amount;
        System.out.println("Deposited ₱" + amount +
                " to Checking Account. New Balance: ₱" + balance);
    }

    @Override
    public void withdraw(double amount) {
        if (balance - amount >= -overdraftLimit) {
            balance -= amount;
            System.out.println("Withdrew ₱" + amount +
                    " from Checking Account. New Balance: ₱" + balance);
        } else {
            System.out.println("Withdrawal exceeds overdraft limit.");
        }
    }

    @Override
    public void displayAccountInfo() {
        System.out.println("\n=== Checking Account Information ===");
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Balance: ₱" + balance);
        System.out.println("Overdraft Limit: ₱" + overdraftLimit);
    }
}
