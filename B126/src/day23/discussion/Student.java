
package day23.discussion;

import java.util.Scanner;


public class Student {
    
     int id;
    String name;
    int gradeLevel;
    String course;
    String contactNumber;
    boolean isNewStudent;
    
    

//accessor /getter method    
    public int getid () {
        return id;
    }
    
//mutator / setter method
    public void setId (int id) {
        //member = param
        this.id = id;
    }
    
    // this keyword -> is used to immediately
    //                 refer to the current class object
    
   public String getName () {
       return name;
   }
    
    public void setName (String name) {
        this.name = name;
      
    }
    

    
    public int getGradeLevel () {
        return gradeLevel;
    }
    
    public void setGradeLevel (int gradeLevel) {
        this.gradeLevel = gradeLevel;
    }
    
    public String getcourse () {
        return course;
    }
    
    public void setcourse (String course) {
        this.course = course;
    }
    
    public String getcontactNumber () {
        return contactNumber;
    }
    
    public void setcontactNumber (String contactNumber) {
        this.contactNumber = contactNumber;
    }
    
    public boolean getisNewStudent() {
        return isNewStudent;
    }
    
    public void setisNewStudent (boolean isNewStudent) {
        this.isNewStudent = isNewStudent;
        
    }

   
 
    
  
}
