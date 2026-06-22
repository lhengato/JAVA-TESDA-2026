
package day5;

public class LogicalOperation {
    public static void main(String[] args) {
        int age = 18;
        
        //Logical && -> Both
        //Logical || -> Or
        
        boolean isValidAge = age > 0 && age < 100;
        System.out.println(isValidAge);
        
    }
    
}
