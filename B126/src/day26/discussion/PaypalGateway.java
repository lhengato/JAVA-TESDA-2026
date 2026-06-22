/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package day26.discussion;


public class PaypalGateway extends PaymentGateway {
    
    @Override
    public void printReceipt (double amount) {
   
        System.out.println("Processing credit card paymentf "+ amount );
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
    // your real logic here
    System.out.println("Processing payment of $" + amount + " via PayPal");
}
    
}
