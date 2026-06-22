
package day18;



import java.util.Random;



public class Exercise12_Gato {
    
    public static void main(String[] args) {
//------------------------------------------------------------------------------       
        int num = 13;
        System.out.print("Identify if add or even:  ");
        boolean isEven = num %2 == 0;
        System.out.println(isEven);
        System.out.println("");      
//------------------------------------------------------------------------------
        System.out.println("Print your name 50 times");
        printName ("Marilyn"); 
//------------------------------------------------------------------------------
        double squareRoot = Math.sqrt(64);
        System.out.println("Square root of a certain variable   ");
        System.out.println(squareRoot);
//------------------------------------------------------------------------------
        double exponent = Math.pow(13, 26);
        System.out.println("power of a number using base and exponent");
        System.out.println(exponent);
        
 //------------------------------------------------------------------------------
        Random random = new Random();
        System.out.println("print a random number between 1 and 100"); 
        for (int i = 0; i < 1; i++) {
            int randomNumber = random.nextInt(100) + 1;
            System.out.println((i + 1) + randomNumber);
        }
 //------------------------------------------------------------------------------
        Exercise12_Gato obj = new Exercise12_Gato ();
        System.out.println("Get the area of a circle using the given radius    ");
        System.out.println(obj.getAreaOfCircle (7));
 //-----------------------------------------------------------------------------  
        System.out.println("Identify if a person is a voter or not");
        obj.isVoter(16);
//-----------------------------------------------------------------------------         
        System.out.println("Get the length of a certain word");
        System.out.println(obj.getWordLength("Marilyn"));
//-----------------------------------------------------------------------------        
        obj.reverseWord("Java is headache! ");
//-----------------------------------------------------------------------------
        obj.personInfo("Marilyn Gato", 20);
}
    
    


//- a method to identify if a number is odd or even      
      
    public boolean isEven(int num) {
    return num % 2 == 0;
    }
   
//- a method to print your name 50 times    
    public static void printName (String name) {
        for (int i = 0; i < 50; i++) {
            System.out.println(name);
           
        }
    }

//- a method to get the square root of a certain variable       
    public double squareRoot () {
        return (Math.sqrt(64));
    }
                       
//- a method to get the power of a number using base and exponent  
    public double exponent () {
        return (double) (Math.pow(13, 26));
    }
    
//- a method to print a random number between 1 and 100
    public static void random(int random) {
         for (int i = 0; i < 1; i++) {
           System.out.println((i + 1) + random); 
        }
        
   }
    
//- a method to get the area of a circle using the given radius
    public double getAreaOfCircle(double radius) {
    return (Math.PI * radius * radius);
    }

//- a method to identify if a person is a voter or not 
    public void isVoter(int age) {
        if (age >= 18) {
        System.out.println("The person is a voter.");
        } else {
        System.out.println("The person is not a voter.");
        }
    }
    
//- a method to get the length of a certain word
    public int getWordLength(String word) {
    return word.length();
    }
               
//- a method to print a certain word in reverse order
    public void reverseWord(String word) {
        for (int i = word.length() - 1; i >= 0; i--) {
        System.out.print(word.charAt(i));
        }
         System.out.println();
    }
    
//- a method to print your full name and age   
    public void personInfo (String fullName, int age) {
    System.out.println("Full Name: " + fullName);
    System.out.println("Age: " + age);
    }

}

