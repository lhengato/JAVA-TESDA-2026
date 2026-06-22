
package day26.discussion;


public class Cat implements Animal {

    @Override
    public void eat() {
        System.out.println("Cat is eating");
    }

    @Override
    public void makeSound() {
        System.out.println("Meow Meow");
    }
    

}

/*
    @Override
    public void makeSound () {
        System.out.println("Meow Meow");
    } 
    
    @Override
    public void eat (String food) {
        System.out.println("The cat is eating" + food);
    }
*/
