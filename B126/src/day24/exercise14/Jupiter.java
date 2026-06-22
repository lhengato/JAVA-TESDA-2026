
package day24.exercise14;


public class Jupiter extends OuterPlanet {
    
    private double diameterKm;
 
    public Jupiter() {
        super("Jupiter", 778_500_000, 95);
        this.diameterKm = 139_820;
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
