
package day24.discussion;

// Dry - Don't repeat yourself
public class Manager extends Employee {
 
    String department;
    
    //constructor
    public Manager(int id, String name, double salary) {
        super(id, name, salary);
    }
    
    @Override
    void work () {
        System.out.println(name + " is managing the"+ department + "department.");
    }
    
}
