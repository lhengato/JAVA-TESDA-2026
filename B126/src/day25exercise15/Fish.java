
package day25exercise15;


public class Fish extends Animal{

  
       @Override
    public void animalDiet(String diet) {
        System.out.println("Fish diet: " + diet);
    }
    
    
    @Override
        public void temperature () {
        System.out.println( " I am a Cold Blooded ");
        
    }
    
}
