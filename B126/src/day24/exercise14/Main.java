/*
1. Using SolarSystem as the base class, create two derived classes InnerPlanet and OuterPlanet.
2. Create classes for each planet and categorized them in the two derived classes.
3. Create a Moon class for planet Earth only and load it with 2 distinct properties.
4. Create at least 2 distinct fields for each planets.
5. Create a Main class that will print all the necessary properties (fields and behaviors).
6. Submit all the java files and one screenshot for the output of Main Class.
*/
package day24.exercise14;


public class Main {
    
   public static void main(String[] args) {
 
        // Inner 
        Mercury mercury = new Mercury();
        Venus venus = new Venus();
        Earth earth = new Earth();
     //   Moon moon = new Moon ();
        Mars mars = new Mars();
 
        // Outer
        Jupiter jupiter = new Jupiter();
        Saturn saturn = new Saturn();
        Uranus uranus = new Uranus();
        Neptune neptune = new Neptune();
        
        System.out.println("****************************************************");
        System.out.println("----------------------------------------------------");
        System.out.println("|>>>>>>>>>>>>***  SOLAR SYSTEM  ***<<<<<<<<<<<<<<<<<");
        System.out.println("----------------------------------------------------");
        System.out.println("****************************************************\n\n");
 
        System.out.println("===================================================");
        System.out.println("                 INNER PLANETS ");
        System.out.println("===================================================");
        System.out.println("---> Mercury");
        mercury.displayInfo();
        System.out.println();
 
        System.out.println("---> Venus");
        venus.displayInfo();
        System.out.println();
 
        System.out.println("---> Earth ");
        earth.displayInfo();
     //   moon.displayInfo();
        System.out.println();
        
 
        System.out.println("---> Mars ");
        mars.displayInfo();
        System.out.println();
 
        System.out.println("===================================================");
        System.out.println("                OUTER PLANETS                      ");
        System.out.println("===================================================");
        System.out.println("---> Jupiter ");
        jupiter.displayInfo();
        System.out.println();
 
        System.out.println("---> Saturn ");
        saturn.displayInfo();
        System.out.println();
 
        System.out.println("---> Uranus ");
        uranus.displayInfo();
        System.out.println();
 
        System.out.println("---> Neptune ");
        neptune.displayInfo();
        System.out.println();
    }
}
