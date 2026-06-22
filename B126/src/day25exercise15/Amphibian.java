/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package day25exercise15;

/**
 *
 * @author universal
 */
public class Amphibian extends Animal{

    @Override
    public void animalDiet(String diet) {
        System.out.println("Amphibian diet: " + diet);
    }
    
    
    @Override
        public void temperature () {
        System.out.println( " I am a Cold Blooded ");
        
    }
}
