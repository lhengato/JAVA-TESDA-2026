/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package day24.exercise14;


public class Uranus extends OuterPlanet{
    
    private double axialTiltDegrees;
 
    public Uranus() {
        super("Uranus", 2_871_000_000L, 27);
        this.axialTiltDegrees = 97.77;
    }
 
    public double getAxialTiltDegrees() {
        return axialTiltDegrees;
    }
 
    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Axial Tilt: " + axialTiltDegrees + " degrees");
    }


}
