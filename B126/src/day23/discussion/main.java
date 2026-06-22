
package day23.discussion;

import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Scanner input = new Scanner (System.in);
        Student stud = new Student ();
        stud.setId(1);
        stud.setName("Marilyn Gato");
        stud.setGradeLevel(4);
        stud.setcourse("Bachelor of Science in Computer Science");
        
        stud.getisNewStudent();
        
        System.out.println("*Student Profile*");
        System.out.println("ID: " + stud.getid());
        System.out.println("Name: " + stud.getName());
        System.out.println("Grade Level: " + stud.getGradeLevel() + "th College");
        System.out.println("Course: " + stud.getcourse());
        System.out.println("New Student: " + stud.getisNewStudent());
        
    }
    
}
