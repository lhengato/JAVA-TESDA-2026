/*
Exercise 7.1 -   Summation of 1 to N
  👉 Objective: Learn to update a variable (sum) inside a loop. 

Task: Write a Java program that computes the sum of numbers from 1 up to N. 
 Example: If N = 5, output should be: 
i = 1, sum = 1 
i = 2, sum = 3 
i = 3, sum = 6 
i = 4, sum = 10
 i = 5, sum = 15 
Final Sum: 15  
*/
package day11;

import java.util.Scanner;

public class Exercise7_1_Gato {
    
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter N= ");
        int n = input.nextInt();

        int sum = 0;

        for (int i = 1; i <= n; i++) {
            sum += i;
            System.out.println("i = " + i + ", sum = " + sum);
        }

        System.out.println("Final Sum: " + sum);

        input.close();
    }
}
    

