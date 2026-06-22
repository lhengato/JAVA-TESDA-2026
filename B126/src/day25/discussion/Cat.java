
package day25.discussion;

//Single Level of Inheritance
public class Cat extends Animal {
    
    //Overriding method
    @Override
    public void sound () {
        System.out.println("Meow Meow");
    }
    
    @Override
    public void eat () {
        System.out.println("The cat is eating");
    }
    
}
 