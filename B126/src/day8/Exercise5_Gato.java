
package day8;

import java.util.Scanner;

public class Exercise5_Gato {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);  
       

        // Simulate dialing *143#      
        System.out.println("Dial *143# to access Globe Services");
        System.out.print("Enter USSD Code: ");
        String ussdCode = input.nextLine();
        System.out.println("");        
        
        if (!ussdCode.equals("*143#")) {
          return; // return statement is used to terminate a method
        }
        
  
        
        // Display menu
        System.out.println("    * Load Registration *");
        
        System.out.println(""); // new line 
        System.out.println("[1] Go+");
        System.out.println("[2] Go");
        System.out.println("[3] GoEXTRA");
        System.out.println("[4] UNLI 5G");
        System.out.println("[5] ALLNET");
        
        System.out.print("Enter a choice: ");
        int choice = input.nextInt();
        System.out.println("");
        
        
        

        // Process user's choice
        switch (choice) {
//----------Option 1 Go+ -------------------------------------------------------
            case 1:
                System.out.println("    *** Go+ Promos ***  ");
                System.out.println("[1] Go+99");
                System.out.println("[2] Go+129");
                System.out.println("[3] Go+149");
                System.out.print("Enter a choice: ");
                int subMenuPromo1 = input.nextInt();
                System.out.println("");
                    switch(subMenuPromo1) {
                        case 1:
                            System.out.println("    *** Go+99 Promo ***  ");   
                            System.out.println("-> Get 8 GB for all sites + 8GB 7 Days");    
                            System.out.println("    [1] Subscribe");
                            System.out.println("    [2] Back");
                            System.out.println("    [3] Exit");
                            System.out.print("Enter a choice: ");
                                int GoPromo1 = input.nextInt();
                                System.out.println("");
                                    switch(GoPromo1) {  
                                        case 1:
                                           System.out.println("You are now subscribed to Go+99.");
                                           System.out.println(   "Thank you "); 

                                    }
                            break;
                
                        case 2: 
                            System.out.println("    *** Go+129 Promo ***  ");   
                            System.out.println("-> Get 10 GB for all sites + 10GB for 7 Days");
                            System.out.println("    [1] Subscribe");
                            System.out.println("    [2] Back");
                            System.out.println("    [3] Exit");
                            System.out.print("Enter a choice: ");
                            int GoPromo2 = input.nextInt(); 
                            System.out.println("");
                                    switch (GoPromo2) {
                                        case 1:                                   
                                            System.out.println("You are now subscribed to Go+129.");
                                            System.out.println(   "Thank you ");  
                                    }
                            break;        
                  
                        case 3:    
                            System.out.println("    *** Go+149 Promo ***  ");   
                            System.out.println("-> Get 12 GB for all sites + 12GB for 7 Days");
                            System.out.println("    [1] Subscribe");
                            System.out.println("    [2] Back");
                            System.out.println("    [3] Exit");           
                            System.out.print("Enter a choice: ");
                            int GoPromo3 = input.nextInt(); 
                            System.out.println("");
                                    switch (GoPromo3) {
                                        case 1:                                   
                                            System.out.println("You are now subscribed to Go+149.");
                                            System.out.println(   "Thank you ");       
                                    }        
                            
                    }  
            break;        
//----------Option 2 GoSAKTO ----------------------------------------------------
            case 2:
                System.out.println("    *** Go+ Promos ***  ");
                System.out.println("[1] GoSakto99");
                System.out.println("[2] GoSakto149");
                System.out.println("[3] GoSakto199");
                System.out.print("Enter a choice: ");
                int subMenuPromo2 = input.nextInt();
                System.out.println("");
                    switch(subMenuPromo2) {
                        case 1:
                            System.out.println("    *** GoSAKTO99 Promo ***  ");   
                            System.out.println("-> Get 8GB for facebook + 8GB all sites 7 for Days");    
                            System.out.println("    [1] Subscribe");
                            System.out.println("    [2] Back");
                            System.out.println("    [3] Exit");
                            System.out.print("Enter a choice: ");
                                int GoPromo1 = input.nextInt();
                                System.out.println("");
                                    switch(GoPromo1) {  
                                        case 1:
                                            System.out.println("You are now subscribed to GoSAKTO99.");
                                            System.out.println(   "Thank you ");     
                                    }
                            break;
                
                        case 2: 
                            System.out.println("    *** GoSAKTO149 Promo ***  ");   
                            System.out.println("-> Get 10GB for Facebook + 10GB all sites for 7Days");
                            System.out.println("    [1] Subscribe");
                            System.out.println("    [2] Back");
                            System.out.println("    [3] Exit");
                            System.out.print("Enter a choice: ");
                            int GoPromo2 = input.nextInt(); 
                            System.out.println("");
                                    switch (GoPromo2) {
                                        case 1:                                   
                                            System.out.println("You are now subscribed to GoSAKTO149.");
                                            System.out.println(   "Thank you ");  
                                    }
                            break;        
                  
                        case 3:    
                            System.out.println("    *** GoSAKTO199 Promo ***  ");   
                            System.out.println("-> Get 12 GB for all sites + 12GB for tiktok and facebook for 7 Days");
                            System.out.println("    [1] Subscribe");
                            System.out.println("    [2] Back");
                            System.out.println("    [3] Exit");           
                            System.out.print("Enter a choice: ");
                            int GoPromo3 = input.nextInt(); 
                            System.out.println("");
                                    switch (GoPromo3) {
                                        case 1:                                   
                                            System.out.println("You are now subscribed to GoSAKTO199.");
                                            System.out.println(   "Thank you ");       
                                    }        
                            
                    }     
            break;
//----------Option 3 GoEXTRA ---------------------------------------------------- 
            case 3:
                System.out.println("    *** Go+ Promos ***  ");
                System.out.println("[1] GoEXTRA99");
                System.out.println("[2] GoEXTRA149");
                System.out.println("[3] GoEXTRA199");
                System.out.print("Enter a choice: ");
                int subMenuPromo3 = input.nextInt();
                System.out.println("");
                    switch(subMenuPromo3) {
                        case 1:
                            System.out.println("    *** GoEXTRA99 Promo ***  ");   
                            System.out.println("-> Get 8GB for facebook + Unli Call and Text Allnet for 7 for Days");    
                            System.out.println("    [1] Subscribe");
                            System.out.println("    [2] Back");
                            System.out.println("    [3] Exit");
                            System.out.print("Enter a choice: ");
                                int GoPromo1 = input.nextInt();
                                System.out.println("");
                                    switch(GoPromo1) {  
                                        case 1:
                                            System.out.println("You are now subscribed to GoSAKTO99.");
                                            System.out.println(   "Thank you ");     
                                    }
                            break;
                
                        case 2: 
                            System.out.println("    *** GoEXTRA149 Promo ***  ");   
                            System.out.println("-> Get 12GB for Facebook + Unli Call and Text Allnet for 7Days");
                            System.out.println("    [1] Subscribe");
                            System.out.println("    [2] Back");
                            System.out.println("    [3] Exit");
                            System.out.print("Enter a choice: ");
                            int GoPromo2 = input.nextInt(); 
                            System.out.println("");
                                    switch (GoPromo2) {
                                        case 1:                                   
                                            System.out.println("You are now subscribed to GoEXTRA149.");
                                            System.out.println(   "Thank you ");  
                                    }
                            break;        
                  
                        case 3:    
                            System.out.println("    *** GoEXTRA199 Promo ***  ");   
                            System.out.println("-> Get 12 GB for all sites + Unli Call and Text Allnet for 14 Days");
                            System.out.println("    [1] Subscribe");
                            System.out.println("    [2] Back");
                            System.out.println("    [3] Exit");           
                            System.out.print("Enter a choice: ");
                            int GoPromo3 = input.nextInt(); 
                            System.out.println("");
                                    switch (GoPromo3) {
                                        case 1:                                   
                                            System.out.println("You are now subscribed to GoEXTRA199.");
                                            System.out.println(   "Thank you ");       
                                    }        
                            
                    }             
            break;        
//----------Option4 UNLI 5G ---------------------------------------------------
            case 4:
                System.out.println("    *** UNLI 5G Promos ***  ");
                System.out.println("[1] UNLI 5G 99");
                System.out.println("[2] UNLI 5G 149");
                System.out.println("[3] UNLI 5G 199");
                System.out.print("Enter a choice: ");
                int subMenuPromo4 = input.nextInt();
                System.out.println("");
                    switch(subMenuPromo4) {
                        case 1:
                            System.out.println("    *** UNLI 5G 99 Promo ***  ");   
                            System.out.println("-> Get UNLI 5G for 3 for Days");    
                            System.out.println("    [1] Subscribe");
                            System.out.println("    [2] Back");
                            System.out.println("    [3] Exit");
                            System.out.print("Enter a choice: ");
                                int GoPromo1 = input.nextInt();
                                System.out.println("");
                                    switch(GoPromo1) {  
                                        case 1:
                                            System.out.println("You are now subscribed to UNLI 5G 99.");
                                            System.out.println(   "Thank you ");     
                                    }
                            break;
                
                        case 2: 
                            System.out.println("    *** UNLI 5G 149 Promo ***  ");   
                            System.out.println("-> Get UNLI 5G for 5Days");
                            System.out.println("    [1] Subscribe");
                            System.out.println("    [2] Back");
                            System.out.println("    [3] Exit");
                            System.out.print("Enter a choice: ");
                            int GoPromo2 = input.nextInt(); 
                            System.out.println("");
                                    switch (GoPromo2) {
                                        case 1:                                   
                                            System.out.println("You are now subscribed to UNLI 5G 149.");
                                            System.out.println(   "Thank you ");  
                                    }
                            break;        
                  
                        case 3:    
                            System.out.println("    *** UNLI 5G 199 Promo ***  ");   
                            System.out.println("-> Get UNLI 5G for 7 Days");
                            System.out.println("    [1] Subscribe");
                            System.out.println("    [2] Back");
                            System.out.println("    [3] Exit");           
                            System.out.print("Enter a choice: ");
                            int GoPromo3 = input.nextInt(); 
                            System.out.println("");
                                    switch (GoPromo3) {
                                        case 1:                                   
                                            System.out.println("You are now subscribed to UNLI 5G 199.");
                                            System.out.println(   "Thank you ");       
                                    }        
                           
                    }
            break;        
                    
//----------Option5 ALLNET-----------------------------------------------------
             case 5:
                System.out.println("    *** ALLNET Promos ***  ");
                System.out.println("[1] ALLNET99");
                System.out.println("[2] ALLNET149");
                System.out.println("[3] ALLNET199");
                System.out.print("Enter a choice: ");
                int subMenuPromo5 = input.nextInt();
                System.out.println("");
                    switch(subMenuPromo5) {
                        case 1:
                            System.out.println("    *** ALLNET99 Promo ***  ");   
                            System.out.println("-> Get ALLNET CALL n TEXT for 10Days");    
                            System.out.println("    [1] Subscribe");
                            System.out.println("    [2] Back");
                            System.out.println("    [3] Exit");
                            System.out.print("Enter a choice: ");
                                int GoPromo1 = input.nextInt();
                                System.out.println("");
                                    switch(GoPromo1) {  
                                        case 1:
                                            System.out.println("You are now subscribed to ALLNET99.");
                                            System.out.println(   "Thank you ");   
                                          
                                    }
                            break;
                
                        case 2: 
                            System.out.println("    *** ALLNET149 Promo ***  ");   
                            System.out.println("-> Get ALLNET CALL n TEXT for 15Days");
                            System.out.println("    [1] Subscribe");
                            System.out.println("    [2] Back");
                            System.out.println("    [3] Exit");
                            System.out.print("Enter a choice: ");
                            int GoPromo2 = input.nextInt(); 
                            System.out.println("");
                                    switch (GoPromo2) {
                                        case 1:                                   
                                            System.out.println("You are now subscribed to ALLNET149.");
                                            System.out.println(   "Thank you ");  
                                            break;
                                    }
                            break;        
                  
                        case 3:    
                            System.out.println("    *** ALLNET199 Promo ***  ");   
                            System.out.println("-> Get ALLNET CALL n TEXT for 15 Days");
                            System.out.println("    [1] Subscribe");
                            System.out.println("    [2] Back");
                            System.out.println("    [3] Exit");           
                            System.out.print("Enter a choice: ");
                            int GoPromo3 = input.nextInt(); 
                            System.out.println("");
                                    switch (GoPromo3) {
                                        case 1:                                   
                                            System.out.println("You are now subscribed to ALLNET199.");
                                            System.out.println(   "Thank you ");    
                                          
                                    }        
                            break;
                    }
                    
        input.close();
        }
    }
}





//=============================================================================
//        Scanner input = new Scanner(System.in);
//
//        // Simulate dialing *143#      
//        System.out.println("Dial *143# to access Globe Services");
//        System.out.print("Enter USSD Code: ");
//        String ussdCode = input.nextLine();
//        System.out.println("");        
//        
//        if (!ussdCode.equals("*143#")) {
//          return; // return statement is used to terminate a method
//        }
//        
//        // Display menu
//        System.out.println("    * Load Registration *");
//        
//        System.out.println(""); // new line 
//        System.out.println("[1] Go+");
//        System.out.println("[2] Go");
//        System.out.println("[3] GoEXTRA");
//        System.out.println("[4] UNLI 5G");
//        System.out.println("[5] ALLNET");
//        
//        System.out.print("Enter a choice: ");
//        int choice = input.nextInt();
//        System.out.println("");
//        
//        System.out.println("    *** Go+ Promos ***  ");   
//        
//        System.out.println(""); // new line 
//        System.out.println("[1] Go+99");
//        System.out.println("[2] Go+129");
//        System.out.println("[3] Go+149");
//        
//        
//        System.out.print("Enter a choice: ");
//        int choice2= input.nextInt();
//        System.out.println("");
//        
//        System.out.println("    *** Go+99 Promo ***  ");   
//        System.out.println("-> Get 8 GB for all sites + 8GB"); 
//        
//        System.out.println("[1] Subcribe");
//        System.out.println("[2] Back");
//        System.out.println("[3] Exit");
//        
//        System.out.print("Enter a choice: ");
//        int choice3= input.nextInt();
//        System.out.println();
//
//        // Process user's choice
//        switch (choice) {
//            case 1:
//                System.out.println("You are now subscribed to Go+99.");
//                break;
//
//            case 2:
//                System.out.println("You are now subscribed to Go+129.");
//                break;
//
//            case 3:
//                System.out.println("You are now subscribed to Go+149.");
//                break;
//
//            default:
//                System.out.println("Invalid choice. Please try again.");
//        }
//        
//        switch  (choice2) {
//            case 1:
//                System.out.println("");
//        }
//
//        input.close();
//    }
//}
    

//============================================================================

//import java.util.Scanner;
//
///**
// *
// * @author Yuno
// */
//// Code Progression
//// Method of Java
//public class Exercise5_Gato {
//
//    public static void main(String[] args) {
//////@@ -23,42 +21,60 @@
////            return; // return statement is used to terminate a method
////        }
//        Scanner scanner = new Scanner(System.in);
//        
//        System.out.println("* Load Registration *");
//        // Main Menu
//        //System.out.println(""); // new line 
//        System.out.println("\n\n\n* Load Registration *");
//        
//        System.out.println("    [1] Unli Text");
//        System.out.println("    [2] Unli Call");
//        System.out.println("    [3] Unli Call N Text");
//        int choice = scanner.nextInt();
//        System.out.print("Enter choice: ");
//        int mainMenuChoice = scanner.nextInt();
//
//        switch(choice) {
//        switch(mainMenuChoice) {
//            case 1:
//                // 3 days + 500mb
//                // 5 days + 1gb
//                // 7 days + 2gb
//                choice = scanner.nextInt();
//                switch(choice) {
//                // Sub-Menu for Unli Text
//                System.out.println("\n\n\n *** Enjoy Unli Text ***");
//                System.out.println("    [1] 1 Day for P10");
//                System.out.println("    [2] 3 Days for P30");
//                System.out.println("    [3] 5 Days for P50");
//                System.out.print("Enter choice: ");
//                int subMenuChoice = scanner.nextInt();
//                switch(subMenuChoice) {
//                    case 1:
//                        // 3 days + 500mb
//                        System.out.println("\n\n\n-> Get Unli Text good for 1 Day for only P10");
//                        System.out.println("    [1] Subscribe");
//                        System.out.println("    [2] Back");
//                        System.out.println("    [3] Exit");
//                        System.out.print("Enter choice: ");
//                        int confirmationChoice = scanner.nextInt();
//                        
//                        if (confirmationChoice == 1) {
//                            System.out.println("\n\n\nCongratulations you are subscribe to Unli Text for 1 Day.");
//                            
//                        } else if (confirmationChoice == 2){
//                            // back
//                        } else {
//                            System.out.println("Thank You!");
//                            return;
//                        }
//                        
//                        break;
//                        // // confirmation
//                        // 1 subscribe
//                        // 2 cancel
//                        // 3 exit
////                        choice = scanner.nextInt();
////                        if (true) {
////                            
////                        } else {
////                        }
//
//                    case 2:
//                        // 5 days + 1gb
//                        break;
//                        // Sub-Menu for Unli Call
//                        System.out.println("    [1] 1 Day for P30");
//                        System.out.println("    [2] 3 Days for P50");
//                        System.out.println("    [3] 5 Days for P70");
//                            break;
//
//                }
//                // block of code for unli text
//                break;
//            case 2:
//                // block of code for unli call
//                break;
//        }
//    }
//}
//}
////


//package day8;
//
//import java.util.Scanner;
//
//// Code Progression
//// Method of Java
//public class Exercise5_Gato {
//    
//    public static void main(String[] args) {
//        Scanner scanner = new Scanner(System.in);
//        System.out.println("Dial *143# to access Globe Services");
//        System.out.print("Enter USSD Code: ");
//        String ussdCode = scanner.nextLine();
//        
////        if (!ussdCode.equals("*143#")) {
////            return; // return statement is used to terminate a method
////        }
//        
//        // Main Menu
//        //System.out.println(""); // new line 
//        System.out.println("\n\n\n* Load Registration *");
//        
//        System.out.println("    [1] Unli Text");
//        System.out.println("    [2] Unli Call");
//        System.out.println("    [3] Unli Call N Text");
//        System.out.print("Enter choice: ");
//        int mainMenuChoice = scanner.nextInt();
//        
//        switch(mainMenuChoice) {
//            case 1:
//                // Sub-Menu for Unli Text
//                System.out.println("\n\n\n *** Enjoy Unli Text ***");
//                System.out.println("    [1] 1 Day for P10");
//                System.out.println("    [2] 3 Days for P30");
//                System.out.println("    [3] 5 Days for P50");
//                System.out.print("Enter choice: ");
//                int subMenuChoice = scanner.nextInt();
//                switch(subMenuChoice) {
//                    case 1:
//                        System.out.println("\n\n\n-> Get Unli Text good for 1 Day for only P10");
//                        System.out.println("    [1] Subscribe");
//                        System.out.println("    [2] Back");
//                        System.out.println("    [3] Exit");
//                        System.out.print("Enter choice: ");
//                        int confirmationChoice = scanner.nextInt();
//                        
//                        if (confirmationChoice == 1) {
//                            System.out.println("\n\n\nCongratulations you are subscribe to Unli Text for 1 Day.");
//                            
//                        } else if (confirmationChoice == 2){
//                            // back
//                        } else {
//                            System.out.println("Thank You!");
//                            return;
//                        }
//                        
//                        break;
//
//                    case 2:
//                        // Sub-Menu for Unli Call
//                        System.out.println("    [1] 1 Day for P30");
//                        System.out.println("    [2] 3 Days for P50");
//                        System.out.println("    [3] 5 Days for P70");
//                            break;
//                        
//                }
//                // block of code for unli text
//                break;
//            case 2:
//                // block of code for unli call
//                break;
//        }
//    }
//}
////