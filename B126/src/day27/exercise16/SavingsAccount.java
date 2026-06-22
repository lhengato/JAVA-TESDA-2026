
package day27.exercise16;


public class SavingsAccount extends Account implements Transaction {

    private double interestRate;

    public SavingsAccount(String accountNumber, String accountHolder,
                          double balance, double interestRate) {
        super(accountNumber, accountHolder, balance);
        this.interestRate = interestRate;
    }

    @Override
    public void deposit(double amount) {
        balance += amount;
        System.out.println("Deposited ₱" + amount +
                " to Savings Account. New Balance: ₱" + balance);
    }

    @Override
    public void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
            System.out.println("Withdrew ₱" + amount +
                    " from Savings Account. New Balance: ₱" + balance);
        } else {
            System.out.println("Insufficient funds in Savings Account.");
        }
    }

    @Override
    public void displayAccountInfo() {
        System.out.println("\n=== Savings Account Information ===");
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Balance: ₱" + balance);
        System.out.println("Interest Rate: " + interestRate + "%");
    }
}

