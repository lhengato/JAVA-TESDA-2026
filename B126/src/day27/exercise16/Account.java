/*
Title: Accounting Transactions

Create a simple program to model accounting transactions using abstract classes
and interfaces. Follow the instructions below:

Create an abstract class named Account with the following properties.
Fields: accountNumber (String), accountHolder (String), and balance (double).
Abstract method: displayAccountInfo().
Create two non-abstract subclasses of Account:
1. SavingsAccount: Implement the displayAccountInfo method to print information specific to savings accounts, such as the interest rate.
2. CheckingAccount: Implement the displayAccountInfo method to print information specific to checking accounts, such as the overdraft limit.

Create an interface named Transaction with methods deposit(double amount) and withdraw(double amount).
Implement the Transaction interface in both SavingsAccount and CheckingAccount classes. 
In the implementation, update the balance based on the transaction type and print a message indicating the transaction details.
*/
package day27.exercise16;


public abstract class Account {
    protected String accountNumber;
    protected String accountHolder;
    protected double balance;

    public Account(String accountNumber, String accountHolder, double balance) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = balance;
    }

    public abstract void displayAccountInfo();
}

