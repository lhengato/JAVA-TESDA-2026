
package day25.discussion;

//Single Level of Inheritance
public class Dog extends Animal {
    
    
    //Overriding method
    @Override
    public void sound () {
        System.out.println("Arf Arf");
    }
    
    @Override
    public void eat () {
        System.out.println("The cat is eating");
    }
        
}
