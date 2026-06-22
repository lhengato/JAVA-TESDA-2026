/*
Create a program that:  

1. Declares an array of 10 integers.

2. Allows the user to enter 10 numbers.

3.  Displays:
  All numbers entered  
  The sum of all elements  
  The average  
  Sample Input :
  12 8 15 20 5 10 18 7 25 9


 Sample Output   :
 Numbers: 12 8 15 20 5 10 18 7 25 9
 Sum: 129 
 Average: 12.9
*/
package day14;

import java.util.Scanner;

public class SingleDimentionArray {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        int[] numbers = new int[10];
        int sum = 0;

        // Input 10 numbers
        System.out.println("Enter 10 numbers:");
        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = sc.nextInt();
            sum += numbers[i];
        }

        // Calculate average
        double average = (double) sum / numbers.length;

        // Display numbers
        System.out.print("Numbers: ");
        for (int i = 0; i < numbers.length; i++) {
            System.out.print(numbers[i] + " ");
        }

        // Display sum and average
        System.out.println("\nSum: " + sum);
        System.out.println("Average: " + average);

        sc.close();
           
    }
    
    }

