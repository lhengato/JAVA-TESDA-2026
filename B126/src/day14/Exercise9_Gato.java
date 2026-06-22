/*
1. Create a Java program that calculates and displays the average grades of multiple students.

2. The program should:
Ask the user to enter the number of students and number of subjects.
Prompt the user to input the name of each subject.
For each student:
                    - Ask for the student’s name.
                    - Ask for the grade in each subject.
Compute the average grade for each student.
Display the results in a Grades Report table showing:
                 - Student name
                 - Grades for each subject
                 - Average grade (with two decimal places)
3. Follow the format of the provided in the attached picture.
*/
package day14;

import java.util.Scanner;

public class Exercise9_Gato {
    
    public static void main(String[] args) {
        
        System.out.println("==================================================");
        System.out.println("           Average Calculator");
        System.out.println("==================================================");
     
        Scanner sc = new Scanner(System.in);
     
        System.out.print("Enter number of Students: ");
        int numstudents = sc.nextInt();
        sc.nextLine();//buffer
        System.out.print("Enter number of Subjects: ");
        int numsubjects = sc.nextInt();
        sc.nextLine();//buffer
             
        String[] namesubjects = new String [numsubjects];
        System.out.println("");
       
        for (int sub = 0; sub < namesubjects.length ; sub++) {
            System.out.print("Enter Subject " + (sub + 1) + ": ");
            namesubjects [sub] = sc.nextLine();  
            //sc.nextLine();
            
         }
        System.out.println();
        
        String[] namestudent = new String [numstudents];
        int [][] grades = new int [numstudents][numsubjects];
        System.out.println("");
        
        for (int stu = 0; stu < namestudent.length; stu++) {
            int total = 0;           
            System.out.print("Name of student " + (stu + 1) + ": ");
            namestudent [stu] = sc.nextLine();    
            
            
            System.out.println("Enter grades of each subject: ");          
        
            for (int grade = 0; grade < namesubjects.length; grade++) {
                
                System.out.print(namesubjects [grade] + ": ");
                grades[stu][grade] = sc.nextInt();
                
                total += grades[stu][grade];
                System.out.print("");
                          
            }
            double average = (double) total / namesubjects.length;
            sc.nextLine();
//            System.out.println("----------------------------------");
//            System.out.printf("Average: %.2f \n", average);
//            System.out.println("----------------------------------");
//            System.out.println("");         
        }
              
        System.out.println("==================================================");
        System.out.println("                GRADES REPORT                     ");
        System.out.println("==================================================");
        
        System.out.print("Student \t");
        for (String namesubject : namesubjects) {
            System.out.print(namesubject + "\t");
        }
        
        System.out.println("Average");
        System.out.println("--------------------------------------------------");
        
        for (int stu = 0; stu < namestudent.length; stu++) {
            int total = 0;
            System.out.print(namestudent[stu] + "\t\t");       
            for (int grade = 0; grade < namesubjects.length; grade++) {                
                System.out.print(grades [stu][grade] + "\t");
                total += grades[stu][grade];
            }
            double average = (double) total / namesubjects.length;
            System.out.printf("\t %.2f \n", average);
                
            }
        
        
        
     }
     
     
 }
       
       

    
     
     
     

//    
//     System.out.println("");
//        
//     String subj1 = "Subject 1: ";
//     String subj2 = "Subject 2: ";
//     
//         for (int subject = 0; subject < 1; subject++) {
//            System.out.print("Enter subjects names:");     
//            System.out.println("");
//            System.out.print(subj1);
//            subj1 = sc.nextLine (); 
//            System.out.print(subj2);
//            subj2 = sc.nextLine ();
//             System.out.println(subject);
//                 
//        }
//    
//    System.out.println("");
//    
//    String student1 = "Winter";
//    String student2 = "Summer";
//    
//       for (int sub = 0; sub < 1; sub++) { 
//           System.out.print("Name of Student 1: ");
//           student1 = sc.nextLine();
//         }   
//        for (int sub = 0; sub < 2; sub++) {
//            System.out.println("Enter grades for each subject: ");
//            student1 = sc.nextLine();
//            
//            
//        }
           
           
            
            
            
       
        
        
        
               
            
            
           
            
//            String student1 = "Winter";
//            String subject1 = "Filipino: 78";
//            String subject2 = "English: 80";
//            
//            String student2 = "Winter";
//            String subject1 = "Filipino: 78";
//            String subject2 = "English: 80";
            
            
    
    

