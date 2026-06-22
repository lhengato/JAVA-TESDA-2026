
package day25exercise15;

/*
mammal.animalDiet("plants, meat, or both");
reptile.animalDiet("meat, plants, or both");
bird.animalDiet("seeds, fruits, insects, or meat");
amphibian.animalDiet("insects and small animals");
fish.animalDiet("plants, algae, insects, or smaller fish");

Mammal	Warm-blooded
Reptile	Cold-blooded
Bird	Warm-blooded
Amphibian	Cold-blooded
Fish	Cold-blooded
*/
public class Main {
    
    public static void main(String[] args) {
        
        Mammal mammal = new Mammal();
        Reptile reptile = new Reptile();
        Bird bird = new Bird();
        Amphibian amphibian = new Amphibian();
        Fish fish = new Fish();
        
        System.out.println("==================================================");
        System.out.println("            ANIMALS DIET AND TEMPERATURE          ");
        System.out.println("==================================================");

        System.out.println("\n\nn*** MAMMAL ***");
        mammal.animalDiet("Plants, meat, or both");
        System.out.println("Human? " + Mammal.isHumanClass(true));

        System.out.println("\n*** REPTILE ***");
        reptile.animalDiet("Mostly meat");

        System.out.println("\n*** BIRD ***");
        bird.animalDiet("Seeds, fruits, and insects");
        bird.temperature();

        System.out.println("\n*** AMPHIBIAN ***");
        amphibian.animalDiet("Insects, worms and small animal");
        amphibian.temperature();

        System.out.println("\n*** FISH ***");
        fish.animalDiet("Algae, plants, and smaller fish");
        fish.temperature();
    }
        
    
    
}
