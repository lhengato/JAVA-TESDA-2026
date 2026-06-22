
package day24.exercise14;


public class Neptune extends OuterPlanet {
    
    private double surfaceTemperatureC;
 
    public Neptune() {
        super("Neptune", 4_495_000_0000L, 14);
        this.surfaceTemperatureC = -214;
    }
 
    public double getSurfaceTemperatureC() {
        return surfaceTemperatureC;
    }
 
    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Surface Temperature: " + surfaceTemperatureC + " C");
    }


}
 