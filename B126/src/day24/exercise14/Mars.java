package day24.exercise14;

public class Mars extends InnerPlanet {
    
    private int numberOfMoons;
 
    public Mars() {
        super("Mars", 227_900_000, true);
        this.numberOfMoons = 2;
    }
 
    public int getNumberOfMoons() {
        return numberOfMoons;
    }
 
    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Number of Moons: " + numberOfMoons);
    }
}
