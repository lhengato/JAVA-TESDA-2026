/*
Exercise 7.4 – Arithmetic Sequence (Sum and Product)  
  👉 Objective: Combine both sum and product in the arithmetic sequence.

Task: Write a Java program that prints the first N terms of an arithmetic sequence, shows the process, and computes both sum and product. 
Example: startNumber = 1, commonDifference = 10, n = 10, output should be:   
Sum: 1 + 6 + 11 + 16 + 21 + 26 + 31 + 36 + 41 + 46 = 235
Product: 1 * 6 * 11 * 16 * 21 * 26 * 31 * 36 * 41 * 46 = 1213563326976
*/
package day11;

import java.util.Scanner;

public class Exercise7_4_Gato {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("startNumber= ");
        int startNumber = input.nextInt();

        System.out.print("commonDifference= ");
        int commonDifference = input.nextInt();

        System.out.print("N= ");
        int n = input.nextInt();

        long product = 1;
        int sum = 0;
        int num = startNumber;

        System.out.print("Sum: ");

        for (int i = 1; i <= n; i++) {
            System.out.print(num);

            sum += num;

            if (i < n) {
                System.out.print(" + ");
            }

            num += commonDifference;
        }

        System.out.println(" = " + sum);

        num = startNumber;

        System.out.print("Product: ");

        for (int i = 1; i <= n; i++) {
            System.out.print(num);

            product *= num;

            if (i < n) {
                System.out.print(" * ");
            }

            num += commonDifference;
        }

        System.out.println(" = " + product);

        input.close();
    }
}
