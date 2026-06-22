
package day24.exercise14;


public class OuterPlanet extends SolarSystem {
    
    // Extra field specific to outer (gas giant) planets
    protected int numberOfKnownMoons;
 
    public OuterPlanet(String name, long distanceFromSunKm, int numberOfKnownMoons) {
        super(name, distanceFromSunKm);
        this.numberOfKnownMoons = numberOfKnownMoons;
    }
 
    public int getNumberOfKnownMoons() {
        return numberOfKnownMoons;
    }
 
    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Type: Outer Planet (Gas Giant)");
        System.out.println("Number of Known Moons: " + numberOfKnownMoons);
    }
}