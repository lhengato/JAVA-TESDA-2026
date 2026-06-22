
package day24.discussion;

// this -> current class object
// super -> parent class object
public class Developer extends Employee {
    
    String programmingLanguage;

     //constructor
    public Developer(int id, String name, double salary) {
        super(id, name, salary);
    }
    
    void work () {
            System.out.println(name + " id codingin "+ programmingLanguage);
}
}


//Employee, Manager, Developer
