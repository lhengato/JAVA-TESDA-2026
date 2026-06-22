
package day26.discussion;


public class Dog implements Animal {

    @Override
    public void eat() {
        System.out.println("Dog is eating");
    }

    @Override
    public void makeSound() {
        System.out.println("Arf Arf");
    }
    

}

/*
    @Override
    public  void makeSound () {
        System.out.println("Arf Arf");
    }
    
    @Override
    public void eat (String food) {
        System.out.println("The dog is eating" + food);
    }
*/