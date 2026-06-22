/*
1. Create a super class name Animal.
2. Create these subclasses
    a. Mammal
    b. Reptile
    c. Bird
    d. Amphibian
    e. Fish
3. Add method animalDiet(String diet) in the parent class that does not return anything.
4. Override the method and distribute to all subclasses.
5. Add a static boolean method in Mammal class: isHumanClass (boolean x){}
6. Add temperature method in parent class with method body: System.out.print("...");
7. Override the temperature method in Bird, Amphibian and Fish classes. Note that the method body is depending upon the type of temperature, either Warm-blooded or Cold-blooded    Ex. System.out.print("I am warm-blooded!");
8. Create a Main class that will print all the necessary methods.
 */
package day25exercise15;


public class Animal {
     
    
   // Method that does not return anything
    public void animalDiet(String diet) {
        System.out.println("Diet Type: " + diet);
    }
    
    public void temperature () {
        System.out.println( "...");
        
    }
    
}
