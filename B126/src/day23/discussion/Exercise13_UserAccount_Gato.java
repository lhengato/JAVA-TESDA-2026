/*
 Based on the following, create a class UserAccount that represents a registered user.
Fields: firstName, middleName, lastName, address, email, password
Use encapsulation: make fields private
Provide constructors to set the fields
Provide getter and setter methods
Research and implement validation rules for email and password (e.g., format, length, or other criteria you find appropriate)

3. Create a Main class to:
        Accept user input for all fields (via Scanner)
        Create a UserAccount object using the constructor
        Display the user’s account information (full name, email, address)

*/
package day23.discussion;


public class Exercise13_UserAccount_Gato {
    
   
    private String firstName; 
    private String middleName;
    private String lastName;
    private String address;
    private String email;
    private String password;
    
    public Exercise13_UserAccount_Gato (String firstName, String middleName, String lastName, 
          String address, String email, String password ) {
        
          this.firstName = firstName;
          this.middleName = middleName;
          this.lastName = lastName;
          this.address = address;
                   
          setEmail(email);
          setPassword(password);
        
    }
    //Getter method
    public String getFirstName() {
        return firstName;
    }

    public String getMiddleName() {
        return middleName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getAddress() {
        return address;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }
    
    
    //setter method
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setMiddleName(String middleName) {
        this.middleName = middleName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    // Email Validation
    public void setEmail(String email) {
        if (email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {
            this.email = email;
        } else {
            this.email = "Invalid Email";
        }
    }

    // Password Validation
    public void setPassword(String password) {

        boolean hasUpper = false;
        boolean hasLower = false;
        boolean hasDigit = false;

        if (password.length() >= 10) {

            for (int i = 0; i < password.length(); i++) {

                char ch = password.charAt(i);

                if (Character.isUpperCase(ch)) {
                    hasUpper = true;
                }

                if (Character.isLowerCase(ch)) {
                    hasLower = true;
                }

                if (Character.isDigit(ch)) {
                    hasDigit = true;
                }
            }

            if (hasUpper && hasLower && hasDigit) {
                this.password = password;
                return;
            }
        }

        this.password = "Invalid Password";
    }

    // Display Full Name
    public String getFullName() {
        return firstName + " " + middleName + " " + lastName;
    }
    
}
