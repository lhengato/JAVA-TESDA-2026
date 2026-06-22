
package day25.discussion;


public class Main {
    
    public static void main(String[] args) {

        Payment p1 = new CreditCardPayment ();
        Payment p2 = new PaypalPayment ();
        Payment p3 = new GcashPayment ();
        
        p1.pay(5000);
        p2.pay(1000);
        p3.pay(2000);
        
    }
    
}

//        Employee emp = new Employee(1, "Winter Sum", 20000);
//        Employee emp2 = new Employee(2, "Fall Sp", 25000, "111-222-333");
//        Employee emp3 = new Employee();
//        
