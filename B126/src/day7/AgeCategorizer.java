
package day7;


public class AgeCategorizer {
    public static void main(String[] args) {
        /*  Voters Classification
             -Not yet a voter : <=9
             -School Election: >= 10 && <= 14
             -Local Election : >= 15 && <= 17
             -National Election: >= 18
                */
        
        int age = 18;
        
        if (age <= 9) { //< 9
            System.out.println("Not yet a voter");
        } else if (age >= 10 && age <= 14 ) { //10-14
            System.out.println("School Election"); 
        } else if (age >= 15 && age <= 17) { // 15-17
            System.out.println("Local Election");
        } else 
             System.out.println("National Election"); //70 -100 (age >= 70 && age <= 100 )
         } 
    }
