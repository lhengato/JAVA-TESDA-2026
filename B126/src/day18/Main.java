
package day18;


public class Main {
    
    public static void main(String[] args) {
        
        Laptop laptop = new Laptop (); // Installation
        laptop.color = "Gray";
        laptop.ramInGb = 16;
        laptop.cpu = "i5";
        
        laptop.createProgram();
        laptop.playMusic();
        laptop.watchVideos();
        
        
        
        Laptop laptop2 = new Laptop();
        laptop2.brand = "Acer";
        laptop.color = "White";
        laptop.cpu = "Ryzen 5";
        laptop.ramInGb = 8;
        
        laptop.playMusic();
        laptop.watchVideos();
        
        Laptop laptop3 = new Laptop();
        laptop3.brand = "Acer";
        laptop.color = "White";
        laptop.cpu = "Ryzen 5";
        laptop.ramInGb = 8;
        
        laptop.playMusic();
        laptop.watchVideos();
        
    }
}
    

