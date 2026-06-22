/*
Exercise 7.2 - Product of 1 to N
  👉 Objective: Learn to update a variable (product) inside a loop.  

  Task: Write a Java program that computes the product of numbers from 1 up to N.  
  Example: If N = 5, output should be:

i = 1, product = 1
i = 2, product = 2
i = 3, product = 6 
i = 4, product = 24
i = 5, product = 120 
Final Product: 120
*/

package day11;

import java.util.Scanner;

public class Exercise7_2_Gato {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter N= ");
        int n = input.nextInt();

        long product = 1;

        for (int i = 1; i <= n; i++) {
            product *= i;
            System.out.println("i = " + i + ", product = " + product);
        }

        System.out.println("Final Product: " + product);

        input.close();
    }
}
