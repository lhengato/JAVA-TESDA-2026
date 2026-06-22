
import java.util.Scanner;

public class Exercise3_Gato {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        
        System.out.print("Enter your choice (1-4): ");
        int choice = input.nextInt();

        
        if (choice == 1) {
            System.out.println("You selected Option 1: Start Game");
        } else if (choice == 2) {
            System.out.println("You selected Option 2: Load Game");
        } else if (choice == 3) {
            System.out.println("You selected Option 3: Settings");
        } else if (choice == 4) {
            System.out.println("You selected Option 4: Exit");
        } else {
            System.out.println("Invalid choice. Please try again.");
        }

       
    }
}


/*
1. Create a java program and name it Exercise3_(Yourlastname).java.
2. Write a Java program that asks the user to enter a number (1–4). Based on the input, the program should 
If the user enters 1, print "You selected Option 1: Start Game".
If the user enters 2, print "You selected Option 2: Load Game".
If the user enters 3, print "You selected Option 3: Settings".
If the user enters 4, print "You selected Option 4: Exit".
For any other number, print "Invalid choice. Please try again.".
*/
/*package day6;

import java.util.Scanner;

public class Exercise3_Gato {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner (System.in);
        
        System.out.println("Enter your choice ( 1-4) ");
        String Option1 = "1";
        String Option2 = "2";
        String Option3 = "3";
        String Option4 = "4";
        
        System.out.println("Option 1 ");
        //String choice = sc.nextLine();
        
           
        if (Option1 == "1") {
            System.out.print("You selected Option 1: Start Game");
        } else if  {
            System.out.print("You selected Option 2: Load Game");
        } else kf {
            System.out.print("You selected Option 3: Settings");
        } else if {
            System.out.print("You selected Option 4: Exit");
        } else {
            System.out.print("Invalid choice. Please try again.");
        }

       
    }
} */
    