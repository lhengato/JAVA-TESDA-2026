
package day10;

import java.util.Scanner;

public class Exercise6_1_Gato {
    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter multiplication table: ");
        int number = scanner.nextInt();

        System.out.println("\nMultiplication Table of " + number);

        for (int i = 1; i <= 10; i++) {
            System.out.println(number + " x " + i + " = " + (number * i));
        }
        

        scanner.close();
    }
}
    

