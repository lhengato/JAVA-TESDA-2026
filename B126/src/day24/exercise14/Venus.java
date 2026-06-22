
package day24.exercise14;

public class Venus extends InnerPlanet {
    
    private double surfaceTemperatureC;
 
    public Venus() {
        super("Venus", 108_200_000, true);
        this.surfaceTemperatureC = 464;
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
