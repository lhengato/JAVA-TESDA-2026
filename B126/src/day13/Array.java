
package day13;


public class Array {
    public static void main(String[] args) {
        
        int num=1;
        
        //Traversing an array using loop
        int [] ages = {20, 22, 25, 26, 30, 50, 10, 20, 30};
       
        for (int i = 0; i < ages.length; i++) {
            System.out.println(ages[i]);
            
        }
        //Traversing an array using enhanced for loop/ for-each loop
        for (int age: ages) {
            System.out.println(age);
            
        }
        
       
    }
}
    

//        int num=1;
//        //single dimensional array
//        int [] ages = {20, 22, 25, 26, 30, 50, 10, 20, 30};
//        
//        int[] numbers = new int [5];
//        numbers[0] = 10;
//        numbers[1] = 20;
//        numbers[2] = 30;
//        numbers[3] = 40;
//        numbers[4] = 50;
//        
//        System.out.println(numbers.length);
//    


/*
        //syntax of declaring a variable
        int num =1;
        
        
       //age: 20, 22, 25, 36, 30, 300
       //syntax creating an array
       //indices: 0 1 2 3 4 5
       int [] ages = {20, 22, 25, 26, 30, 50};
        System.out.println(ages[ages.length -1]);
       
        /*
            Different type of errors/exception
            Syntax error/ Compilation Error/ Compile time error/
            Runtime Exception
        */
  //      String[] names = {"Winter" , "Summer", "Fall", "Spring"};
    //    float [] temperature = {35.5f, 36.8f, 35f};
