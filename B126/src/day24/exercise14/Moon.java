
package day24.exercise14;

public class Moon {
    
   
    private String name;
    private double distanceFromEarthKm;
 
    public Moon(String name, double distanceFromEarthKm) {
        this.name = name;
        this.distanceFromEarthKm = distanceFromEarthKm;
    }

    
 
    public String getName() {
        return name;
    }
 
    public double getDistanceFromEarthKm() {
        return distanceFromEarthKm;
    }
 
    public void displayInfo() {
        System.out.println("Moon Name: " + name);
        System.out.println("Distance from Earth: " + distanceFromEarthKm + " km");
    }
}