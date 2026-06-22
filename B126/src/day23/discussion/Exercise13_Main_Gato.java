
package day23.discussion;

import java.util.Scanner;


public class Exercise13_Main_Gato {
    
    public static void main(String[] args) { 
        
        Scanner input = new Scanner (System.in);
        
        System.out.print("Enter First Name: ");
        String firstName = input.nextLine();

        System.out.print("Enter Middle Name: ");
        String middleName = input.nextLine();

        System.out.print("Enter Last Name: ");
        String lastName = input.nextLine();

        System.out.print("Enter Address: ");
        String address = input.nextLine();

        System.out.print("Enter Email: ");
        String email = input.nextLine();

        System.out.print("Enter Password: ");
        String password = input.nextLine();
        
        Exercise13_UserAccount_Gato user = new Exercise13_UserAccount_Gato (firstName, middleName, lastName,
                address, email,password);
       
       System.out.println("\n *** ACCOUNT INFORMATION ***");
       System.out.println("Full Name : " + user.getFullName());
       System.out.println("Email     : " + user.getEmail());
       System.out.println("Address   : " + user.getAddress());
    }
    
}
