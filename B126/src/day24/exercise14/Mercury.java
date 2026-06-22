
package day24.exercise14;


public class Mercury extends InnerPlanet {
    
    private double diameterKm;
 
    public Mercury() {
        super("Mercury", 57_900_000, true);
        this.diameterKm = 4879;
    }
 
    public double getDiameterKm() {
        return diameterKm;
    }
 
    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Diameter: " + diameterKm + " km");
    }
}
