/*
Exercise 7.3 – Arithmetic Sequence (Sum Only)  
  👉 Objective: Introduce arithmetic progression and updating terms (current).

Task: Write a Java program that prints the first N terms of an arithmetic sequence and computes their sum.

Example: startNumber = 1, commonDifference = 5, n = 5, output should be:
1 + 6 + 11 + 16 + 21 = 55  
*/
package day11;

import java.util.Scanner;

public class Exercise7_3_Gato {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("startNumber= ");
        int startNumber = input.nextInt();

        System.out.print("commonDifference= ");
        int commonDifference = input.nextInt();

        System.out.print("N= ");
        int n = input.nextInt();

        int num = startNumber;
        int sum = 0;

        for (int i = 1; i <= n; i++) {
            System.out.print(num);

            sum += num;

            if (i < n) {
                System.out.print(" + ");
            }

            num += commonDifference;
        }

        System.out.println(" = " + sum);

        input.close();
    }
}
    
