
package day26.discussion;


public class CreditCardGateway extends PaymentGateway {
    
    @Override
    public void printReceipt (double amount) {
        System.out.println("Processing credit card payment "+ amount);
/*
        Sample real-world process (hidden from users)
1. Connect to bank API
2. Validate card number, expiry date, CVV
3. Check available balance
4. Deduct amount from account
5. Generate transaction ID
6. Return success/failure message
        */
    }

    @Override
    public void processPayment(double amount) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }
    
}
