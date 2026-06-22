/*
Instructions:
1. Create a program that will categorize a person's age into different groups, such as baby, child, teenager, young adult, adult, or senior.
2. Use a Scanner.
Age: 0 - 2 Category: Baby
Age: 3 -12 Category: Child
Age: 13 -19 Category: Teenager
Age: 20 - 29 Category: Young Adult
Age: 30 - 59 Category: Adult
Age: 60 - 100 Category: Senior
*/

package day7;

import java.util.Scanner;

public class Exercise4_Gato {
    public static void main(String[] args) {
    
    Scanner input = new Scanner(System.in);
        System.out.println("*Age Category *");
        System.out.print("Enter your age: ");
        int age = input.nextInt();
        String Category = "";

        
        if (age >= 0 && age <=120) {
            if (age <= 2) {
               Category = "Baby";
            } else if (age <= 12) {
               Category = "Child";
            } else if (age <= 19) {
               Category = "Teenager";
            } else if (age <= 29) {
               Category = "Young Adult";
            } else if (age <= 59) {
               Category = "Adult";
            } else if (age <= 100) {
               Category = "Senior";
            }
        } else {
                System.out.println("Invalid age entered.");
        }
        
        System.out.println("Category " + Category);
        
        }
}  
  

        // Nested if Statement
        //Valid Age: 0 - 120
        //Code miniization

//    if (age >= 0 && age <= 120) {
//       if (age >=0 && age <= 2) {
//           System.out.println("Baby");     
//           if (age>= 0 && age <= 1) {
//            System.out.println("Makulit");        
//        } else {
//            System.out.println("Mabait");
//        }
//        System.out.println("Child");      
//    } else if (age >= 13 && age <= 19) {
//        System.out.println("Teenager");
//    } else if (age >= 20 && age <= 29) {
//        System.out.println("Young Adult");
//    } else if (age >= 30 && age <= 59) {
//        System.out.println("Adult");
//    } else if (age >= 60 && age <= 100) {
//        System.out.println("Senior");
//        if (age >= 60 && age <=70) {
//            System.out.println("Not yet eligible to pension");
//        } else {
//            System.out.println("Eligible to pension");
//        }
//     } else {
//        System.out.println("Invalid age entered");
//        }
//        
//    }
//}

/* Requirements
Age: 71-100 -> Not yet eligible to pension
Afe: 60-70 -> eligible to pension

*/
