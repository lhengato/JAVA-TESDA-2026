
package day26.discussion;


public class Main {
    public static void main(String[] args) {
        PaymentGateway pg = new PaypalGateway ();
        pg.processPayment(1000);
        pg.printReceipt(5000);
    }
    
 
           
    
    
}

//   public static void main(String[] args) {
//        Animal animal = new Animal ();
//        animal.makeSound();
