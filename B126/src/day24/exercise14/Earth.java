
package day24.exercise14;


public class Earth extends InnerPlanet{
    
    private boolean lightOfEarth;
    private Moon moon; // Earth is the only planet with a Moon object here
 
    public Earth() {
        super("Earth", 149_600_000, true);
        this.lightOfEarth = true;
        this.moon = new Moon("The Moon", 384_400);
    }
 
    public boolean lightOfEarth() {
        return lightOfEarth;
    }
 
    public Moon getMoon() {
        return moon;
    }
 
    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Darkness Light: " + lightOfEarth);
        moon.displayInfo();
    }
}