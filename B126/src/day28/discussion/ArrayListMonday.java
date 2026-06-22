
package day28.discussion;

import java.util.ArrayList;

 class ArrayListMonday {
     
     public static void main(String[] args) {
         //syntax of ArrayList Installation
         ArrayList<String> cars = new ArrayList<>();
         
         //adding an item -> Create operation
         cars.add("Honda");
         cars.add("Ford");
         cars.add("Bugatti");
         cars.add("Mitsubishi");
         cars.add("BYD"); 
        // cars.add(2, "BYD");//indexOf arrange
         
        // System.out.println(cars);
        
        // adding an item -> Read
       // System.out.println(cars.get(0)); //
        
        //adding an item -> Update Operation
         cars.set(0, "Isuzu");//changing of item
         System.out.println("Before: " + cars);
         
         //remove an item
         cars.remove(2);
         cars.remove("Isuzu");
        // cars.removeAll(cars);
         cars.clear();
         System.out.println("After: " + cars);
         
         //getting the size
         System.out.println(cars.size());
     }
    
}
