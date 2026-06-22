
package day25exercise15;

//Add a static boolean method in Mammal class: isHumanClass (boolean x){}
public class Mammal extends Animal {
    
    boolean isHumanClass;

 
    public static boolean isHumanClass (boolean x) {     
        return x;
    }   
    
    @Override
    public void animalDiet(String diet) {
        System.out.println("Mammal diet: " + diet);
    }

   

}
