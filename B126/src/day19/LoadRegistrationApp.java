
package day19;

/*
    input mismatch Exception
    Balance
    Looping
*/
import java.util.Scanner;


public class LoadRegistrationApp{
       
    static Scanner scanner = new Scanner(System.in);
    static double loadBalance = 1000.0; // initial balance
    
    public static void main(String[] args) {
        
        clearScreen();
        validateUssdCode();
        
        
        while (true) {
            try {
                clearScreen();
                mainMenu();
  
            } catch (Exception e) {
                System.out.println("Invalid Input! Please enter a number");
                scanner.nextLine(); // clear buffer
            }
        }
    }
      
    
    public static void validateUssdCode() {
        System.out.println("Dial *143# to access Globe Services");
        System.out.print("Enter USSD Code: ");
        String ussdCode = scanner.nextLine().trim();
        //System.out.println("");        
        
        if (ussdCode.isEmpty() || !ussdCode.equals("*143#")) {
            System.out.println("Invalid USS Code. Exiting....");
            System.exit(0);
          
        }
         mainMenu();
    }
    
    public static void mainMenu() {
        clearScreen();
        System.out.println("\n * Load Registration *");
        
        System.out.println("    [1] Go+");
        System.out.println("    [2] Go");
        System.out.println("    [3] GoEXTRA");
        System.out.println("    [4] UNLI 5G");
        System.out.println("    [5] ALLNET");
        System.out.println("    [6] Check Balance");
        System.out.println("    [7] Exit");
        System.out.print("Enter a choice: ");
        int mainMenuChoice = scanner.nextInt();
        
        switch (mainMenuChoice) {
            case 1:
                goPlusPromo();
                break;
            case 2:
                goPromo();
                break;
            case 3:  
                goExtraPromo();
                break;
            case 4:
                unliFiveGPromo();
                break;
            case 5:    
                allNetPromo();
                break;
            case 6:    
                checkBalance();
                break;
            case 7:
                exitConfirmation();
                break;
            default:
                System.out.println("Invalid Choice!");
                
        }
    }
    
    public static void goPlusPromo() {
        clearScreen();
        System.out.println("\n\n    *** Go+ Promos ***  ");
        System.out.println("    [1] Go+99");
        System.out.println("    [2] Go+129");
        System.out.println("    [3] Go+149");
        System.out.println("    [4] Back");
        System.out.print("Enter a choice: ");
        
        int subMenuPromo = scanner.nextInt();
                
        switch (subMenuPromo) {
            case 1:
                subscriptionConfirmation("8GB Tiktok for all sites + 8GB", 7, 99);
                break;
            case 2:
                subscriptionConfirmation("10GB Tiktok  for all sites + 10GB", 7, 129);
                break;
            case 3:
                subscriptionConfirmation("12GB Tiktok  for all sites + 12GB", 7, 149);
                break;
            case 4:               
                break;
            default:
                System.out.println("Invalid Choice!");
        }
    }
    
    public static void goPromo() {
        clearScreen();
        System.out.println("\n\n    *** Go Promos ***  ");
        System.out.println("    [1] GoSakto99");
        System.out.println("    [2] GoSakto149");
        System.out.println("    [3] GoSakto199");
        System.out.println("    [4] Back");
        System.out.print("Enter a choice: ");
        
        
        int subMenuPromo = scanner.nextInt();
        
        switch(subMenuPromo) {
            case 1:
                subscriptionConfirmation("8GB facebook for all sites + 8GB", 7, 99);
                break;
            case 2:
                subscriptionConfirmation("10GB facebook for all sites + 10GB", 7, 149);
                break;
            case 3:
                subscriptionConfirmation("12GB facebook for all sites + 16GB", 7, 199);
                break;
            case 4:               
                break;
            default:
                System.out.println("Invalid Choice!");
            
        }
        
    }
    
    public static void goExtraPromo() {
        clearScreen();
        System.out.println("\n\n    *** GoEXTRA ***  ");
        System.out.println("    [1] GoEXTRA99");
        System.out.println("    [2] GoEXTRA149");
        System.out.println("    [3] GoEXTRA199");
        System.out.println("    [4] Back");
        System.out.print("Enter a choice: ");
        
        
        int subMenuPromo = scanner.nextInt();
        
        switch(subMenuPromo) {
         
            case 1:
                subscriptionConfirmation(" 8GB for facebook + Unli Call and Text Allnet for", 7, 99);
                break;
            case 2:
                subscriptionConfirmation("12GB for Facebook + Unli Call and Text Allnet for", 7, 149);
                break;
            case 3:
                subscriptionConfirmation("12 GB for all sites + Unli Call and Text Allnet for", 14, 199);
                break;
            case 4:               
                break;
            default:
                System.out.println("Invalid Choice!");
        }
        
    }
    
    public static void unliFiveGPromo() {
        clearScreen();
        System.out.println("\n\n    *** UNLI 5G Promos ***  ");
        System.out.println("    [1] UNLI 5G 99");
        System.out.println("    [2] UNLI 5G 149");
        System.out.println("    [3] UNLI 5G 199");
        System.out.println("    [4] Back");
        System.out.print("Enter a choice: ");
        
        int subMenuPromo = scanner.nextInt();
                
        switch(subMenuPromo) {
            case 1:
                subscriptionConfirmation(" UNLI 5G", 3, 99);
                break;
            case 2:
                subscriptionConfirmation("UNLI 5G", 5, 149);
                break;
            case 3:
                subscriptionConfirmation("UNLI 5G", 7, 199);
                break;
            case 4:               
                break;
            default:
                System.out.println("Invalid Choice!");
            }
         
     }
     
    public static void allNetPromo() {
        clearScreen();
        System.out.println("\n\n    *** ALLNET Promos ***  ");
        System.out.println("    [1] ALLNET99");
        System.out.println("    [2] ALLNET149");
        System.out.println("    [3] ALLNET199");
        System.out.println("    [4] Back");
        System.out.print("Enter a choice: ");
        
        int subMenuPromo = scanner.nextInt();
        
        switch(subMenuPromo) {
            case 1:
                subscriptionConfirmation(" ALLNET CALL n TEXT", 7, 99);
                break;
            case 2:
                subscriptionConfirmation("1ALLNET CALL n TEXT", 10, 149);
                break;
            case 3:
                subscriptionConfirmation("ALLNET CALL n TEXT", 15, 199);
                break;
            case 4:               
                break;
            default:
                System.out.println("Invalid Choice!");
    }
        
}
    
    public static void subscriptionConfirmation(String promo, int days, int price) {
        clearScreen();
        System.out.println("\n-> Get " + promo + " good for " + days + " Day/s for only P" + price);    
        System.out.println("    [1] Subscribe");
        System.out.println("    [2] Back");
        System.out.println("    [3] Exit");
        System.out.print("Enter a choice: ");
         
         
         int confirmationChoice = scanner.nextInt();
         
         if (confirmationChoice == 1) {
             if (loadBalance >= price) {
                loadBalance -= price;
                System.out.println("\n\nCongratulations you are subscribe to " + promo + " for " + days + " Day/days.");
            } else {
                System.out.println("Insufficient Balance! Please reload.");
            }

        } else if (confirmationChoice == 2) {
            return;
        } else {
             exitConfirmation();
         }
    }
    
    public static void checkBalance() {
        
        System.out.println("\n\nYour curentload balance is: P" + loadBalance);
    }
    
    public static void exitConfirmation() {
        
        scanner.nextLine();
        System.out.println("\nAre you sure you really want to exit? ");
        System.out.print("Type Y to proceed: ");
        
        scanner.nextLine();
        char choice = scanner.nextLine().trim().charAt(0);
        
        if (choice == 'Y' || choice == 'y') {
            System.out.println("Exiting.....");
            System.exit(0);
        } 
       
    
    }
    
    public static void clearScreen() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }
}

/*
    return  -> exit method
    break   ->  exit loop/switch
    System.exit() -> exit system
 */


/*
    How to run Java Program in terminal
Steps:
    1. Check Java Installation
    2. Navigate to project folder 
*/