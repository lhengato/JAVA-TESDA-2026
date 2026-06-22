
package day26.discussion;


public abstract class PaymentGateway {
    
    public abstract void processPayment (double amount);
    
/*
        Sample real-world process (hidden from users)
1. Connect to bank API
2. Validate card number, expiry date, CVV
3. Check available balance
4. Deduct amount from account
5. Generate transaction ID
6. Return success/failure message
 */
    
    public void printReceipt (double amount) {
        System.out.println("Payment of "+ amount + " processed successfully.");
 
    }
}
