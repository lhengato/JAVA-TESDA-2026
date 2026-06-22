/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package day24.exercise14;


public class Saturn extends OuterPlanet {
    
    private boolean hasRings;
 
    public Saturn() {
        super("Saturn", 1_434_000_000, 146);
        this.hasRings = true;
    }
 
    public boolean hasRings() {
        return hasRings;
    }
 
    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Has Rings: " + hasRings);
    }
}
