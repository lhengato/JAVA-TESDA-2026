
//package day6;
//
//import java.util.Scanner;
//public class IfStatement {
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in); // Create an object of scanner
//        
//        System.out.println("*Log In*");
//        String username = "winter";
//        String password = "winter123";
//        
//        System.out.print("Enter username: ");
//        String inputtedUsername = sc.nextLine(); // consume user input
//        System.out.print("Enter password: ");
//        String inputtedPassword = sc.nextLine();
//        
//        if (username.equals(inputtedUsername)&& password.equals(inputtedPassword)) {
//            System.out.println("LoggedIn Successfully!");
//        } else {
//            System.out.println("Logged In Failed");
//        }
//        
//    }
//}
   /* public static void main(String[] args) {
//Relational Operator; Comparison and Equalit
        int x = 10;
        int y = 20;
        
        if (x < y); {
            System.out.println("X is less than Y");
    }
        else {
                System.out.println("X is not less than Y");
                }
            
    }
    
    */
    
  /*  public static void main(String[] args) {
        String gender = "Female";
        
        if (gender == "Male") {
            System.out.println("I am Handsome.");
        }
        else {
            System.out.println("I am beautiful.");
        }
    }*/

 /* public static void main(String[] args) {
          
String city = "Manila";

    if (city == "Manila") {
       System.out.println("City is Manila");
    } else if (city== "Quezon City") {
        System.out.println("City is Quezon  City");
    } else if (city == "Davao City") {
        System.out.println("City is Davao City");        
    } else {
        System.out.println("Invalid City");
}*/
  



package day6;

import java.util.Scanner;
public class IfStatement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); // Create an object of scanner
        

        System.out.println("* Login In *");
        String email = "winter@gmail.com";
        String password = "winter123";
        
        boolean IfStatement = false;
        while(!IfStatement){
            System.out.print("\n\nEnter email: ");
            String inputtedEmail = sc.nextLine(); // consume user name
            System.out.print("Enter password: ");
            String inputtedPassword = sc.nextLine(); // consume user password

            if (email.equals(inputtedEmail) && password.equals(inputtedPassword)) {
                System.out.println("Logged In Successfully!");
                // Main Menu / Home
                IfStatement = true;
            } else {
                System.out.println("Logged In Failed");
            }
            sc.close(); // close the scanner
        }
    }
}
        
        
