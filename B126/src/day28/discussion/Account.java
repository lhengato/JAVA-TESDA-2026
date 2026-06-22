
package day28.discussion;

//ENUM INSIDE THE CLASS
public class Account {
    
    enum UserLevel {
        STANDARD_USER,
        ADMIN,
        SUPERADMIN
    }
    
    public static void main(String[] args) {
        UserLevel userLevel = UserLevel.STANDARD_USER;

    switch (userLevel) {
        
        case STANDARD_USER:
            System.out.println("This user is Standard user only");
            break;

        case ADMIN:    
            System.out.println("This user is Admin user only");
            break;

        case SUPERADMIN:
            System.out.println("This user is Super Admin user only");
            break;

    }        
}
    
    
    

    
//    //CONDITIONAL METHOD
//    public static void main(String[] args) {
//        
//        UserLevel userLever = UserLevel.STANDARD_USER;
//        
//        if (userLevel == UserLevel.STANDARD_USER) {
//            System.out.println("This user is standard user only");
//            //Method for standard
//        } else if (userLevel == Userlevel.ADMIN)
//            
//        }else {
//    }
    
}
