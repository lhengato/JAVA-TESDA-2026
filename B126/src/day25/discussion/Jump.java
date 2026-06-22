
package day25.discussion;


public class Jump {
    
    void jump () {}
    
    void jump (int noOfJump) {}
    
    void jump (String animations) {}
    
    void jump(double height) {}
    
    void jump(double height, String animation) {}
    
    void jump( String animation, double height) {}
    
    void jump( String animation,int noOfJump, double height) {}
    
    //ambiguity
    public static void main(String[] args) {
        Jump jump = new Jump ();
        jump.jump("with star star", 3, 5.0 );
        
        String word = "Philippine";
        System.out.println(word.indexOf('i')); //output: 2
        System.out.println(word.indexOf('i', 3)); //output: 4
        System.out.println(word);//Build it method --> word.indexOf
    }
    
}
