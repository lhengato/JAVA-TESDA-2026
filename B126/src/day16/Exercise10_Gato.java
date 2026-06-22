/*
For this activity, you will modify the given code so that:

All generated numbers must be unique (no duplicates at all).
The program still displays 6 unique random numbers in the range 1 to 58.
  📜   Instructions:
1.Open your Lotto Generator Java file.
2. Modify the logic to check if a newly generated number already exists among the previously generated numbers.
3. If the number is already present, generate another number until it is unique.
4. Continue this process until you have exactly 6 unique numbers.
5. Display the 6 unique numbers as output.
*/
package day16;

import java.util.Random;

public class Exercise10_Gato {
    
    public static void main(String[] args) {
        
        Random rand = new Random();
        
        int[] lotto = new int[6];

        for (int i = 0; i < lotto.length; i++) {

            int number;
            boolean duplicate;

            do {
                number = rand.nextInt(58) + 1; // Generates 1 to 58
                duplicate = false;

                // Check if number already exists
                for (int j = 0; j < i; j++) {
                    if (lotto[j] == number) {
                        duplicate = true;
                        break;
                    }
                }

            } while (duplicate);

            lotto[i] = number;
        }

        System.out.println("Your Lotto Numbers are:");

        for (int num : lotto) {
            System.out.println(num + " ");
        }
        
//        Random random = new Random ();
//        
//        System.out.println("Lotto 6 unique number random draw");
//        for (int i = 0; i < 6; i++) {
//            int ramdomNumber = (int) (Math.random() *58) +1;
//            System.out.print(ramdomNumber + " ");
//            
        }
        
    }

    
