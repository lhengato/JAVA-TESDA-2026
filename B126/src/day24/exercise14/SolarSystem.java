
package day24.exercise14;

 
public class SolarSystem {
    
    // Common fields shared by every planet in the solar system
    protected String name;
    protected double distanceFromSunKm;
 
    public SolarSystem(String name, long distanceFromSunKm) {
        this.name = name;
        this.distanceFromSunKm = distanceFromSunKm;
    }
 
    public String getName() {
        return name;
    }
 
    public double getDistanceFromSunKm() {
        return distanceFromSunKm;
    }
 
    // Common behavior every planet (and subclass) inherits
    public void displayInfo() {
        System.out.println("Planet Name: " + name);
        System.out.println("Distance from Sun: " + distanceFromSunKm + " km");
    }
}
