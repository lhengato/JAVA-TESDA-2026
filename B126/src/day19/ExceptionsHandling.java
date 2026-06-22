
package day19;


public class ExceptionsHandling {
    
    
    public static void main(String[] args) {
        int[] evenNumbers = {2,4,5,6,8};
        
        

        
        try {
            System.out.println(evenNumbers[8]);
        } catch (Exception e) {
            System.out.println(e);
        }
        
        System.out.println("Hello");
        
    }
}