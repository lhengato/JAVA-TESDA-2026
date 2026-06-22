

package day24.discussion;


public class Employee {
    
    int id;
    String name;
    double salary;

    public Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }
    
    
    
    void work () {
        System.out.println(name + " is working");
    }
    
    void getDetails () {
        System.out.println("* Profile *");
        System.out.println("ID: " + id );
        System.out.println("Name: " + name);
        System.out.println("Salary: " + salary);
    }
}
