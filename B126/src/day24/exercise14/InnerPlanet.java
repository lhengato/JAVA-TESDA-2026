
package day24.exercise14;

public class InnerPlanet extends SolarSystem {
    
   // Extra field specific to inner (rocky) planets
    protected boolean hasSolidSurface;
 
    public InnerPlanet(String name, long distanceFromSunKm, boolean hasSolidSurface) {
        super(name, distanceFromSunKm);
        this.hasSolidSurface = hasSolidSurface;
    }
 
    public boolean hasSolidSurface() {
        return hasSolidSurface;
    }
 
    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Type: Inner Planet (Rocky)");
        System.out.println("Has Solid Surface: " + hasSolidSurface);
    }
}