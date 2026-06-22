
package day27.exercise16;


public class Main {
    public static void main(String[] args) {

        SavingsAccount savings =
                new SavingsAccount("SA052699", "Marilyn Gato",
                        20000, 2.0);

        CheckingAccount checking =
                new CheckingAccount("052820", "Lhen Gato",
                        10000, 4000);

        // Savings Account Transactions
        savings.displayAccountInfo();
        savings.deposit(1000);
        savings.withdraw(3000);

        // Checking Account Transactions
        checking.displayAccountInfo();
        checking.deposit(2000);
        checking.withdraw(6000);
    }
}